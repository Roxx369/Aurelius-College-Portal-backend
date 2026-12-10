package com.aurelius.portal.service;

import com.aurelius.portal.dto.AttendanceOverviewDTO;
import com.aurelius.portal.model.AttendanceRecord;
import com.aurelius.portal.model.Course;
import com.aurelius.portal.repository.AttendanceRecordRepository;
import com.aurelius.portal.repository.CourseRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class AttendanceService {

    private final AttendanceRecordRepository attendanceRecordRepository;
    private final CourseRepository courseRepository;

    public AttendanceService(AttendanceRecordRepository attendanceRecordRepository, CourseRepository courseRepository) {
        this.attendanceRecordRepository = attendanceRecordRepository;
        this.courseRepository = courseRepository;
    }

    public AttendanceOverviewDTO getCourseAttendanceOverview(String courseCode) {
        String code = (courseCode == null || courseCode.isBlank()) ? "CS401" : courseCode.toUpperCase();
        Course course = courseRepository.findById(code).orElse(null);

        List<AttendanceRecord> records = attendanceRecordRepository.findByCourseCode(code);

        String title = course != null ? course.getTitle() : "Advanced Algorithms";
        String instructor = course != null ? course.getInstructor() : "Dr. Sarah Chen";
        int totalEnrolled = course != null ? course.getEnrolled() : 42;

        int classesConducted = 28;
        String avgAttendance = "91.4%";
        int perfectAttendance = 14;
        int atRiskCount = 3;

        List<AttendanceOverviewDTO.WeeklyAttendancePoint> weeklyData = new ArrayList<>();
        weeklyData.add(new AttendanceOverviewDTO.WeeklyAttendancePoint("Week 1", 38, 4));
        weeklyData.add(new AttendanceOverviewDTO.WeeklyAttendancePoint("Week 2", 40, 2));
        weeklyData.add(new AttendanceOverviewDTO.WeeklyAttendancePoint("Week 3", 36, 6));
        weeklyData.add(new AttendanceOverviewDTO.WeeklyAttendancePoint("Week 4", 39, 3));
        weeklyData.add(new AttendanceOverviewDTO.WeeklyAttendancePoint("Week 5", 41, 1));
        weeklyData.add(new AttendanceOverviewDTO.WeeklyAttendancePoint("Week 6", 37, 5));

        return new AttendanceOverviewDTO(
            code,
            title,
            instructor,
            classesConducted,
            avgAttendance,
            perfectAttendance,
            totalEnrolled,
            atRiskCount,
            weeklyData,
            records
        );
    }

    public List<AttendanceRecord> getRecordsForCourse(String courseCode) {
        return attendanceRecordRepository.findByCourseCode(courseCode);
    }

    public AttendanceRecord saveRecord(AttendanceRecord record) {
        return attendanceRecordRepository.save(record);
    }
}
