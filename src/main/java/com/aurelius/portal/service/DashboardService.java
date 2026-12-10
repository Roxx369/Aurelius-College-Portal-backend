package com.aurelius.portal.service;

import com.aurelius.portal.dto.DashboardDTO;
import com.aurelius.portal.model.Announcement;
import com.aurelius.portal.repository.AnnouncementRepository;
import com.aurelius.portal.repository.CourseRepository;
import com.aurelius.portal.repository.NotificationRepository;
import com.aurelius.portal.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class DashboardService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final AnnouncementRepository announcementRepository;
    private final NotificationRepository notificationRepository;

    public DashboardService(StudentRepository studentRepository, CourseRepository courseRepository, AnnouncementRepository announcementRepository, NotificationRepository notificationRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.announcementRepository = announcementRepository;
        this.notificationRepository = notificationRepository;
    }

    public DashboardDTO getDashboardData() {
        DashboardDTO dto = new DashboardDTO();

        long studentCount = studentRepository.count();
        long courseCount = courseRepository.count();
        long unreadNotifs = notificationRepository.countByUnreadTrue();

        // 1. Meta
        dto.setMeta(new DashboardDTO.MetaInfo(
            "Aurelius College",
            "Aurelius College Portal",
            "Administrator",
            "Aug 14, 2026",
            "AD",
            (int) unreadNotifs
        ));

        // 2. KPIs
        List<DashboardDTO.KPICard> kpis = new ArrayList<>();
        kpis.add(new DashboardDTO.KPICard("students", "Total Students", "1,247", 1247, "+4.2%", "positive", "users", "blue"));
        kpis.add(new DashboardDTO.KPICard("courses", "Active Courses", "342", 342, "+2.4%", "positive", "book", "gold"));
        kpis.add(new DashboardDTO.KPICard("faculty", "Faculty Members", "87", 87, "+1", "positive", "user-check", "teal"));
        kpis.add(new DashboardDTO.KPICard("attendance", "Avg. Attendance", "89.4%", 89.4, "+1.2%", "positive", "percent", "purple"));
        dto.setKpis(kpis);

        // 3. Enrollment Trend
        List<DashboardDTO.EnrollmentPoint> trend = new ArrayList<>();
        trend.add(new DashboardDTO.EnrollmentPoint("Aug", 1050));
        trend.add(new DashboardDTO.EnrollmentPoint("Sep", 1080));
        trend.add(new DashboardDTO.EnrollmentPoint("Oct", 1060));
        trend.add(new DashboardDTO.EnrollmentPoint("Nov", 1100));
        trend.add(new DashboardDTO.EnrollmentPoint("Dec", 1090));
        trend.add(new DashboardDTO.EnrollmentPoint("Jan", 1130));
        dto.setEnrollmentTrend(trend);

        // 4. Grade Distribution
        List<DashboardDTO.GradePoint> grades = new ArrayList<>();
        grades.add(new DashboardDTO.GradePoint("A", 312, "#34d399", 25.0));
        grades.add(new DashboardDTO.GradePoint("B", 489, "#60a5fa", 39.2));
        grades.add(new DashboardDTO.GradePoint("C", 276, "#fb923c", 22.1));
        grades.add(new DashboardDTO.GradePoint("D", 127, "#ef4444", 10.2));
        grades.add(new DashboardDTO.GradePoint("F", 43, "#f43f5e", 3.5));
        dto.setGradeDistribution(grades);

        // 5. Department Attendance
        List<DashboardDTO.DeptAttendancePoint> deptAtt = new ArrayList<>();
        deptAtt.add(new DashboardDTO.DeptAttendancePoint("Comp. Sci.", 92, "Comp. Sci."));
        deptAtt.add(new DashboardDTO.DeptAttendancePoint("Engineering", 86, "Engineering"));
        deptAtt.add(new DashboardDTO.DeptAttendancePoint("Business", 78, "Business"));
        deptAtt.add(new DashboardDTO.DeptAttendancePoint("Sciences", 89, "Sciences"));
        deptAtt.add(new DashboardDTO.DeptAttendancePoint("Humanities", 76, "Humanities"));
        deptAtt.add(new DashboardDTO.DeptAttendancePoint("Medicine", 95, "Medicine"));
        dto.setDepartmentAttendance(deptAtt);

        // 6. Recent Announcements
        List<Announcement> announcements = announcementRepository.findAllByOrderByIdDesc();
        dto.setRecentAnnouncements(announcements.stream().limit(3).toList());

        return dto;
    }
}
