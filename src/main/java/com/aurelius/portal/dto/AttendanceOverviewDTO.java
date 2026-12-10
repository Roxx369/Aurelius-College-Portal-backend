package com.aurelius.portal.dto;

import com.aurelius.portal.model.AttendanceRecord;
import java.util.List;

public class AttendanceOverviewDTO {

    private String code;
    private String title;
    private String instructor;
    private int classesConducted;
    private String avgAttendance;
    private int perfectAttendance;
    private int totalEnrolled;
    private int atRiskCount;
    private List<WeeklyAttendancePoint> weeklyData;
    private List<AttendanceRecord> records;

    public AttendanceOverviewDTO() {}

    public AttendanceOverviewDTO(String code, String title, String instructor, int classesConducted, String avgAttendance, int perfectAttendance, int totalEnrolled, int atRiskCount, List<WeeklyAttendancePoint> weeklyData, List<AttendanceRecord> records) {
        this.code = code;
        this.title = title;
        this.instructor = instructor;
        this.classesConducted = classesConducted;
        this.avgAttendance = avgAttendance;
        this.perfectAttendance = perfectAttendance;
        this.totalEnrolled = totalEnrolled;
        this.atRiskCount = atRiskCount;
        this.weeklyData = weeklyData;
        this.records = records;
    }

    public static class WeeklyAttendancePoint {
        private String week;
        private int present;
        private int absent;

        public WeeklyAttendancePoint(String week, int present, int absent) {
            this.week = week;
            this.present = present;
            this.absent = absent;
        }

        public String getWeek() { return week; }
        public int getPresent() { return present; }
        public int getAbsent() { return absent; }
    }

    // Getters and Setters
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getInstructor() { return instructor; }
    public void setInstructor(String instructor) { this.instructor = instructor; }

    public int getClassesConducted() { return classesConducted; }
    public void setClassesConducted(int classesConducted) { this.classesConducted = classesConducted; }

    public String getAvgAttendance() { return avgAttendance; }
    public void setAvgAttendance(String avgAttendance) { this.avgAttendance = avgAttendance; }

    public int getPerfectAttendance() { return perfectAttendance; }
    public void setPerfectAttendance(int perfectAttendance) { this.perfectAttendance = perfectAttendance; }

    public int getTotalEnrolled() { return totalEnrolled; }
    public void setTotalEnrolled(int totalEnrolled) { this.totalEnrolled = totalEnrolled; }

    public int getAtRiskCount() { return atRiskCount; }
    public void setAtRiskCount(int atRiskCount) { this.atRiskCount = atRiskCount; }

    public List<WeeklyAttendancePoint> getWeeklyData() { return weeklyData; }
    public void setWeeklyData(List<WeeklyAttendancePoint> weeklyData) { this.weeklyData = weeklyData; }

    public List<AttendanceRecord> getRecords() { return records; }
    public void setRecords(List<AttendanceRecord> records) { this.records = records; }
}
