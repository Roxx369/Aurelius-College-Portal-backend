package com.aurelius.portal.model;

import jakarta.persistence.*;

@Entity
@Table(name = "attendance_records")
public class AttendanceRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "course_code", nullable = false)
    private String courseCode;

    @Column(name = "student_id", nullable = false)
    private String studentId;

    @Column(name = "student_name", nullable = false)
    private String studentName;

    @Column(name = "initials", length = 4)
    private String initials;

    @Column(nullable = false)
    private Integer present;

    @Column(nullable = false)
    private Integer absent;

    @Column(name = "attendance_rate", nullable = false)
    private String rate; // e.g. "86%"

    @Column(nullable = false)
    private String status; // good, warning, at-risk

    public AttendanceRecord() {}

    public AttendanceRecord(String courseCode, String studentId, String studentName, Integer present, Integer absent, String rate, String status) {
        this.courseCode = courseCode;
        this.studentId = studentId;
        this.studentName = studentName;
        this.present = present;
        this.absent = absent;
        this.rate = rate;
        this.status = status;
        this.initials = Student.generateInitials(studentName);
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCourseCode() { return courseCode; }
    public void setCourseCode(String courseCode) { this.courseCode = courseCode; }

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { 
        this.studentName = studentName; 
        this.initials = Student.generateInitials(studentName);
    }

    public String getInitials() { return initials; }
    public void setInitials(String initials) { this.initials = initials; }

    public Integer getPresent() { return present; }
    public void setPresent(Integer present) { this.present = present; }

    public Integer getAbsent() { return absent; }
    public void setAbsent(Integer absent) { this.absent = absent; }

    public String getRate() { return rate; }
    public void setRate(String rate) { this.rate = rate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
