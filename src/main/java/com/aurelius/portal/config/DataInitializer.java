package com.aurelius.portal.config;

import com.aurelius.portal.model.*;
import com.aurelius.portal.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final AnnouncementRepository announcementRepository;
    private final AttendanceRecordRepository attendanceRecordRepository;
    private final ScheduleRepository scheduleRepository;
    private final NotificationRepository notificationRepository;

    public DataInitializer(StudentRepository studentRepository, CourseRepository courseRepository, AnnouncementRepository announcementRepository, AttendanceRecordRepository attendanceRecordRepository, ScheduleRepository scheduleRepository, NotificationRepository notificationRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.announcementRepository = announcementRepository;
        this.attendanceRecordRepository = attendanceRecordRepository;
        this.scheduleRepository = scheduleRepository;
        this.notificationRepository = notificationRepository;
    }

    @Override
    public void run(String... args) {
        // 1. Seed Students
        if (studentRepository.count() == 0) {
            studentRepository.saveAll(List.of(
                new Student("STU001", "Arjun Patel", "Computer Science", "3rd Year", new BigDecimal("3.87"), 94, "active"),
                new Student("STU002", "Maria Santos", "Engineering", "2nd Year", new BigDecimal("3.62"), 88, "active"),
                new Student("STU003", "James Oduya", "Business", "4th Year", new BigDecimal("3.41"), 79, "active"),
                new Student("STU004", "Yuki Tanaka", "Sciences", "1st Year", new BigDecimal("3.95"), 97, "active"),
                new Student("STU005", "Fatima Al-Hassan", "Medicine", "3rd Year", new BigDecimal("3.78"), 92, "active"),
                new Student("STU006", "Lucas Bernardi", "Humanities", "2nd Year", new BigDecimal("3.15"), 71, "warning"),
                new Student("STU007", "Priya Krishnan", "Computer Science", "4th Year", new BigDecimal("3.92"), 96, "active"),
                new Student("STU008", "Omar Abdullah", "Engineering", "1st Year", new BigDecimal("2.87"), 65, "at-risk")
            ));
        }

        // 2. Seed Courses
        if (courseRepository.count() == 0) {
            courseRepository.saveAll(List.of(
                new Course("CS401", "Advanced Algorithms", "3 cr", "Dr. Sarah Chen", 42, "Mon/Wed 9:00–10:30", "Computer Science"),
                new Course("ENG301", "Structural Engineering", "4 cr", "Prof. James Okafor", 38, "Tue/Thu 11:00–12:30", "Engineering"),
                new Course("BUS201", "Corporate Finance", "3 cr", "Dr. Priya Sharma", 65, "Mon/Wed/Fri 2:00–3:00", "Business"),
                new Course("PHY201", "Quantum Mechanics", "4 cr", "Prof. David Kim", 29, "Tue/Thu 9:00–10:30", "Sciences"),
                new Course("HUM101", "World Literature", "3 cr", "Dr. Elena Vasquez", 55, "Mon/Wed 3:00–4:30", "Humanities"),
                new Course("MED401", "Clinical Pharmacology", "4 cr", "Prof. Robert Walsh", 31, "Wed/Fri 8:00–9:30", "Medicine")
            ));
        }

        // 3. Seed Announcements
        if (announcementRepository.count() == 0) {
            announcementRepository.saveAll(List.of(
                new Announcement("Mid-Semester Examination Schedule Published", "high", "Examinations", "Aug 12, 2026", "Academic Office", "The examination committee has finalized the mid-semester schedule. All students are advised to check their timetables on the student portal and prepare accordingly."),
                new Announcement("Library Hours Extended During Finals Week", "medium", "Facilities", "Aug 11, 2026", "Library Services", "The central library will remain open 24 hours during finals week (Aug 18–22). Additional study rooms will be available for group sessions via the library portal."),
                new Announcement("Annual Research Symposium — Call for Papers", "medium", "Events", "Aug 10, 2026", "Research Office", "The 14th Annual Research Symposium will be held September 15, 2026. Faculty and graduate students are invited to submit abstracts by August 25."),
                new Announcement("Scholarship Applications Open for Spring 2027", "high", "Financial", "Aug 8, 2026", "Financial Aid", "Merit-based and need-based scholarships for Spring 2027 are now accepting applications. Apply through the financial aid portal before September 1, 2026."),
                new Announcement("Campus Fiber Network Upgrade Maintenance Window", "medium", "Infrastructure", "Aug 6, 2026", "IT Infrastructure", "Core routing equipment in Science Wing B and Engineering Block will undergo scheduled firmware upgrades this Saturday from 01:00 to 05:00 AM.")
            ));
        }

        // 4. Seed Attendance Records for CS401
        if (attendanceRecordRepository.count() == 0) {
            attendanceRecordRepository.saveAll(List.of(
                new AttendanceRecord("CS401", "STU001", "Arjun Patel", 24, 4, "86%", "good"),
                new AttendanceRecord("CS401", "STU002", "Maria Santos", 26, 2, "93%", "good"),
                new AttendanceRecord("CS401", "STU003", "James Oduya", 23, 5, "82%", "warning"),
                new AttendanceRecord("CS401", "STU004", "Yuki Tanaka", 27, 1, "96%", "good"),
                new AttendanceRecord("CS401", "STU005", "Fatima Al-Hassan", 25, 3, "89%", "good"),
                new AttendanceRecord("CS401", "STU006", "Lucas Bernardi", 20, 8, "71%", "warning"),
                new AttendanceRecord("CS401", "STU007", "Priya Krishnan", 27, 1, "96%", "good"),
                new AttendanceRecord("CS401", "STU008", "Omar Abdullah", 18, 10, "64%", "at-risk")
            ));
        }

        // 5. Seed Schedule
        if (scheduleRepository.count() == 0) {
            scheduleRepository.saveAll(List.of(
                new ScheduleItem("Monday", "09:00 - 10:30", "CS401", "Advanced Algorithms", "Hall 302", "Dr. Sarah Chen"),
                new ScheduleItem("Monday", "14:00 - 15:00", "BUS201", "Corporate Finance", "Auditorium A", "Dr. Priya Sharma"),
                new ScheduleItem("Tuesday", "09:00 - 10:30", "PHY201", "Quantum Mechanics", "Physics Lab 2", "Prof. David Kim"),
                new ScheduleItem("Tuesday", "11:00 - 12:30", "ENG301", "Structural Engineering", "Hall 108", "Prof. James Okafor"),
                new ScheduleItem("Wednesday", "09:00 - 10:30", "CS401", "Advanced Algorithms", "Hall 302", "Dr. Sarah Chen"),
                new ScheduleItem("Wednesday", "15:00 - 16:30", "HUM101", "World Literature", "Seminar Room 4", "Dr. Elena Vasquez"),
                new ScheduleItem("Thursday", "11:00 - 12:30", "ENG301", "Structural Engineering", "Hall 108", "Prof. James Okafor"),
                new ScheduleItem("Friday", "08:00 - 09:30", "MED401", "Clinical Pharmacology", "Med Annex 12", "Prof. Robert Walsh")
            ));
        }

        // 6. Seed Notifications
        if (notificationRepository.count() == 0) {
            notificationRepository.saveAll(List.of(
                new NotificationItem("Grade Submission Deadline", "Faculty grade submission for CS401 closes in 48 hours.", "10m ago", true),
                new NotificationItem("New Student Enrollment", "STU009 David Miller enrolled in Structural Engineering.", "1h ago", true),
                new NotificationItem("Attendance Alert", "STU008 Omar Abdullah attendance dropped below 65%.", "3h ago", true),
                new NotificationItem("Faculty Meeting", "Department heads meeting scheduled for Friday at 3:00 PM.", "5h ago", true),
                new NotificationItem("System Backup Complete", "Nightly database snapshot verified and archived.", "1d ago", true)
            ));
        }
    }
}
