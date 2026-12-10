package com.aurelius.portal.service;

import com.aurelius.portal.dto.AssistantResponse;
import com.aurelius.portal.model.Announcement;
import com.aurelius.portal.model.AttendanceRecord;
import com.aurelius.portal.model.Course;
import com.aurelius.portal.model.ScheduleItem;
import com.aurelius.portal.model.Student;
import com.aurelius.portal.repository.AttendanceRecordRepository;
import com.aurelius.portal.repository.AnnouncementRepository;
import com.aurelius.portal.repository.CourseRepository;
import com.aurelius.portal.repository.ScheduleRepository;
import com.aurelius.portal.repository.StudentRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
@Transactional(readOnly = true)
public class AssistantService {

    private static final int REQUIRED_ATTENDANCE = 75;
    private static final Pattern NUMBER_PATTERN = Pattern.compile("\\b(\\d+)\\b");
    private static final Set<String> ATTENDANCE_TERMS = Set.of("attendance", "present", "absent", "miss");
    private static final Set<String> SCHEDULE_TERMS = Set.of("class", "schedule", "timetable", "today");
    private static final Set<String> MARK_TERMS = Set.of("mark", "marks", "grade", "grades", "gpa", "performing", "performance");
    private static final Set<String> EVENT_TERMS = Set.of("event", "events", "upcoming", "happening", "campus event");

    private final StudentRepository studentRepository;
    private final AttendanceRecordRepository attendanceRecordRepository;
    private final AnnouncementRepository announcementRepository;
    private final CourseRepository courseRepository;
    private final ScheduleRepository scheduleRepository;
    private final ObjectMapper objectMapper;
    private final HttpClient httpClient = HttpClient.newHttpClient();

    @Value("${assistant.ollama.enabled:true}")
    private boolean ollamaEnabled;

    @Value("${assistant.ollama.url:http://localhost:11434}")
    private String ollamaUrl;

    @Value("${assistant.ollama.model:llama3.2}")
    private String ollamaModel;

    public AssistantService(StudentRepository studentRepository,
                             AttendanceRecordRepository attendanceRecordRepository,
                             AnnouncementRepository announcementRepository,
                             CourseRepository courseRepository,
                             ScheduleRepository scheduleRepository,
                             ObjectMapper objectMapper) {
        this.studentRepository = studentRepository;
        this.attendanceRecordRepository = attendanceRecordRepository;
        this.announcementRepository = announcementRepository;
        this.courseRepository = courseRepository;
        this.scheduleRepository = scheduleRepository;
        this.objectMapper = objectMapper;
    }

    public AssistantResponse answer(String studentId, String question) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Student identity could not be verified"));
        StudentContext context = buildContext(student, question);
        String intent = classify(question);
        String deterministicAnswer = buildAnswer(student, context, intent);
        String aiAnswer = askOllama(question, context.asPrompt());
        String answer = aiAnswer == null ? deterministicAnswer : aiAnswer;

        return new AssistantResponse(answer, intent, aiAnswer != null,
            List.of("student profile", "attendance records", "course catalog", "class schedule", "campus announcements"));
    }

    private StudentContext buildContext(Student student, String question) {
        List<AttendanceRecord> records = attendanceRecordRepository.findByStudentId(student.getStudentId());
        List<String> courseCodes = records.stream().map(AttendanceRecord::getCourseCode).distinct().toList();
        Map<String, Course> courses = courseRepository.findAllById(courseCodes).stream()
                .collect(Collectors.toMap(Course::getCode, course -> course));
        String today = LocalDate.now().getDayOfWeek().getDisplayName(java.time.format.TextStyle.FULL, Locale.ENGLISH);
        List<ScheduleItem> todaySchedule = courseCodes.isEmpty()
                ? List.of()
                : scheduleRepository.findByDayAndCodeIn(today, courseCodes);
        List<Announcement> events = announcementRepository.findByCategoryOrderByDateDesc("Events");
        return new StudentContext(student, records, courses, todaySchedule, events, question);
    }

    private String classify(String question) {
        String normalized = question.toLowerCase(Locale.ROOT);
        if (normalized.contains("miss") && (normalized.contains("if") || normalized.contains("more") || normalized.contains("additional"))) return "forecast";
        if (containsAny(normalized, EVENT_TERMS)) return "events";
        if (containsAny(normalized, SCHEDULE_TERMS)) return "schedule";
        if (containsAny(normalized, ATTENDANCE_TERMS)) return "attendance";
        if (normalized.contains("attention") || normalized.contains("low")) return "attention";
        if (containsAny(normalized, MARK_TERMS)) return "performance";
        return "general";
    }

    private String buildAnswer(Student student, StudentContext context, String intent) {
        return switch (intent) {
            case "events" -> eventsAnswer(context);
            case "schedule" -> scheduleAnswer(context);
            case "forecast" -> forecastAnswer(context);
            case "attendance" -> attendanceAnswer(context);
            case "attention" -> attentionAnswer(context);
            case "performance" -> performanceAnswer(student, context);
            default -> "I can help with your attendance, subjects needing attention, available marks or GPA, today's classes, and semester performance. Ask me one of those questions and I will use only your portal records.";
        };
    }

    private String attendanceAnswer(StudentContext context) {
        if (context.records().isEmpty()) return "I could not find attendance records for your student account.";
        String details = context.records().stream()
                .sorted(Comparator.comparing(AttendanceRecord::getCourseCode))
                .map(record -> record.getCourseCode() + " " + record.getRate() + " (" + record.getPresent() + " present, " + record.getAbsent() + " absent)")
                .collect(Collectors.joining("; "));
        int totalPresent = context.records().stream().mapToInt(AttendanceRecord::getPresent).sum();
        int totalClasses = context.records().stream().mapToInt(record -> record.getPresent() + record.getAbsent()).sum();
        int overall = totalClasses == 0 ? 0 : Math.round((totalPresent * 100f) / totalClasses);
        return "Your recorded attendance is " + overall + "% overall. By subject: " + details + ".";
    }

    private String forecastAnswer(StudentContext context) {
        if (context.records().isEmpty()) return "I could not find attendance records to calculate a projection.";
        Matcher matcher = NUMBER_PATTERN.matcher(context.question());
        int missedClasses = matcher.find() ? Integer.parseInt(matcher.group(1)) : 1;
        List<String> warnings = new ArrayList<>();
        for (AttendanceRecord record : context.records()) {
            int projectedTotal = record.getPresent() + record.getAbsent() + missedClasses;
            int projectedRate = projectedTotal == 0 ? 0 : Math.round((record.getPresent() * 100f) / projectedTotal);
            if (projectedRate < REQUIRED_ATTENDANCE) {
                warnings.add(record.getCourseCode() + " would be about " + projectedRate + "%");
            }
        }
        if (warnings.isEmpty()) return "If you miss " + missedClasses + " more class" + (missedClasses == 1 ? "" : "es") + ", none of your recorded subjects is projected below " + REQUIRED_ATTENDANCE + "% based on current records.";
        return "If you miss " + missedClasses + " more class" + (missedClasses == 1 ? "" : "es") + ", these subjects may fall below " + REQUIRED_ATTENDANCE + "%: " + String.join(", ", warnings) + ". This is a projection from current attendance records.";
    }

    private String attentionAnswer(StudentContext context) {
        List<String> lowAttendance = context.records().stream()
                .filter(record -> percentage(record.getRate()) < REQUIRED_ATTENDANCE)
                .map(record -> record.getCourseCode() + " at " + record.getRate())
                .toList();
        if (lowAttendance.isEmpty()) return "No recorded subject is below the " + REQUIRED_ATTENDANCE + "% attendance threshold.";
        return "These subjects need attention because they are below " + REQUIRED_ATTENDANCE + "%: " + String.join(", ", lowAttendance) + ".";
    }

    private String scheduleAnswer(StudentContext context) {
        if (context.todaySchedule().isEmpty()) return "I could not find a class scheduled for you today.";
        return "Today's classes are: " + context.todaySchedule().stream()
                .sorted(Comparator.comparing(ScheduleItem::getTime))
                .map(item -> item.getTime() + " " + item.getCode() + " - " + item.getName() + " in " + item.getRoom())
                .collect(Collectors.joining("; ")) + ".";
    }

    private String eventsAnswer(StudentContext context) {
        if (context.events().isEmpty()) return "I could not find any upcoming campus events in the announcements.";
        return "Upcoming campus events: " + context.events().stream()
                .map(event -> event.getTitle() + " on " + event.getDate() + " - " + event.getContent())
                .collect(Collectors.joining("; ")) + ".";
    }

    private String performanceAnswer(Student student, StudentContext context) {
        String attendance = context.records().isEmpty() ? "no course attendance records" : attendanceAnswer(context);
        return "Your current GPA is " + student.getGpa() + ". " + attendance + " Individual marks are not stored in the available academic records, so I will not guess them.";
    }

    private String askOllama(String question, String context) {
        if (!ollamaEnabled) return null;
        try {
            Map<String, Object> payload = new HashMap<>();
            payload.put("model", ollamaModel);
            payload.put("stream", false);
            payload.put("prompt", "You are Aurelius AI Academic Assistant. Answer only from the supplied student context. " +
                    "Never invent grades, marks, attendance, fees, schedules, or other student data. " +
                    "If the context does not contain the answer, say that it is unavailable. Keep the answer concise.\n\n" +
                    "STUDENT CONTEXT:\n" + context + "\n\nQUESTION:\n" + question);
            String body = objectMapper.writeValueAsString(payload);
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(ollamaUrl + "/api/generate"))
                    .header("Content-Type", "application/json")
                    .timeout(java.time.Duration.ofSeconds(8))
                    .POST(HttpRequest.BodyPublishers.ofString(body))
                    .build();
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() < 200 || response.statusCode() >= 300) return null;
            JsonNode result = objectMapper.readTree(response.body()).get("response");
            return result == null || result.asText().isBlank() ? null : result.asText().trim();
        } catch (Exception ignored) {
            return null;
        }
    }

    private String classifyContext(StudentContext context) {
        return context.records().stream().map(AttendanceRecord::getCourseCode).collect(Collectors.joining(", "));
    }

    private int percentage(String rate) {
        return percentageValue(rate);
    }

    private int percentageValue(String rate) {
        try { return Integer.parseInt(rate == null ? "0" : rate.replace("%", "").trim()); }
        catch (NumberFormatException ignored) { return 0; }
    }

    private boolean containsAny(String text, Set<String> terms) {
        return terms.stream().anyMatch(text::contains);
    }

    private record StudentContext(Student student, List<AttendanceRecord> records, Map<String, Course> courses,
                                  List<ScheduleItem> todaySchedule, List<Announcement> events, String question) {
        private String asPrompt() {
            String coursesText = courses.values().stream()
                    .map(course -> course.getCode() + " | " + course.getTitle() + " | " + course.getInstructor())
                    .collect(Collectors.joining("; "));
            String attendanceText = records.stream()
                    .map(record -> record.getCourseCode() + " | " + record.getRate() + " | present=" + record.getPresent() + " | absent=" + record.getAbsent())
                    .collect(Collectors.joining("; "));
            String scheduleText = todaySchedule.stream()
                    .map(item -> item.getTime() + " | " + item.getCode() + " | " + item.getName() + " | " + item.getRoom())
                    .collect(Collectors.joining("; "));
                String eventsText = events.stream()
                    .map(event -> event.getTitle() + " | " + event.getDate() + " | " + event.getContent())
                    .collect(Collectors.joining("; "));
            return "studentId=" + student.getStudentId() + "; name=" + student.getName() + "; GPA=" + student.getGpa() +
                    "; department=" + student.getDepartment() + "; year=" + student.getYear() +
                    "\nCOURSES: " + coursesText + "\nATTENDANCE: " + attendanceText + "\nTODAY: " + scheduleText +
                    "\nCAMPUS EVENTS: " + eventsText;
        }
    }
}