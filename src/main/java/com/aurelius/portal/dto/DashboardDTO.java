package com.aurelius.portal.dto;

import com.aurelius.portal.model.Announcement;
import java.util.List;
import java.util.Map;

public class DashboardDTO {

    private MetaInfo meta;
    private List<KPICard> kpis;
    private List<EnrollmentPoint> enrollmentTrend;
    private List<GradePoint> gradeDistribution;
    private List<DeptAttendancePoint> departmentAttendance;
    private List<Announcement> recentAnnouncements;

    public DashboardDTO() {}

    public static class MetaInfo {
        private String institution;
        private String portalName;
        private String role;
        private String currentDate;
        private String adminInitials;
        private int unreadNotifications;

        public MetaInfo(String institution, String portalName, String role, String currentDate, String adminInitials, int unreadNotifications) {
            this.institution = institution;
            this.portalName = portalName;
            this.role = role;
            this.currentDate = currentDate;
            this.adminInitials = adminInitials;
            this.unreadNotifications = unreadNotifications;
        }

        public String getInstitution() { return institution; }
        public String getPortalName() { return portalName; }
        public String getRole() { return role; }
        public String getCurrentDate() { return currentDate; }
        public String getAdminInitials() { return adminInitials; }
        public int getUnreadNotifications() { return unreadNotifications; }
    }

    public static class KPICard {
        private String id;
        private String label;
        private String value;
        private Number raw;
        private String trend;
        private String trendType;
        private String icon;
        private String theme;

        public KPICard(String id, String label, String value, Number raw, String trend, String trendType, String icon, String theme) {
            this.id = id;
            this.label = label;
            this.value = value;
            this.raw = raw;
            this.trend = trend;
            this.trendType = trendType;
            this.icon = icon;
            this.theme = theme;
        }

        public String getId() { return id; }
        public String getLabel() { return label; }
        public String getValue() { return value; }
        public Number getRaw() { return raw; }
        public String getTrend() { return trend; }
        public String getTrendType() { return trendType; }
        public String getIcon() { return icon; }
        public String getTheme() { return theme; }
    }

    public static class EnrollmentPoint {
        private String month;
        private int value;

        public EnrollmentPoint(String month, int value) {
            this.month = month;
            this.value = value;
        }

        public String getMonth() { return month; }
        public int getValue() { return value; }
    }

    public static class GradePoint {
        private String grade;
        private int count;
        private String color;
        private double pct;

        public GradePoint(String grade, int count, String color, double pct) {
            this.grade = grade;
            this.count = count;
            this.color = color;
            this.pct = pct;
        }

        public String getGrade() { return grade; }
        public int getCount() { return count; }
        public String getColor() { return color; }
        public double getPct() { return pct; }
    }

    public static class DeptAttendancePoint {
        private String dept;
        private int rate;
        private String label;

        public DeptAttendancePoint(String dept, int rate, String label) {
            this.dept = dept;
            this.rate = rate;
            this.label = label;
        }

        public String getDept() { return dept; }
        public int getRate() { return rate; }
        public String getLabel() { return label; }
    }

    // Getters and Setters
    public MetaInfo getMeta() { return meta; }
    public void setMeta(MetaInfo meta) { this.meta = meta; }

    public List<KPICard> getKpis() { return kpis; }
    public void setKpis(List<KPICard> kpis) { this.kpis = kpis; }

    public List<EnrollmentPoint> getEnrollmentTrend() { return enrollmentTrend; }
    public void setEnrollmentTrend(List<EnrollmentPoint> enrollmentTrend) { this.enrollmentTrend = enrollmentTrend; }

    public List<GradePoint> getGradeDistribution() { return gradeDistribution; }
    public void setGradeDistribution(List<GradePoint> gradeDistribution) { this.gradeDistribution = gradeDistribution; }

    public List<DeptAttendancePoint> getDepartmentAttendance() { return departmentAttendance; }
    public void setDepartmentAttendance(List<DeptAttendancePoint> departmentAttendance) { this.departmentAttendance = departmentAttendance; }

    public List<Announcement> getRecentAnnouncements() { return recentAnnouncements; }
    public void setRecentAnnouncements(List<Announcement> recentAnnouncements) { this.recentAnnouncements = recentAnnouncements; }
}
