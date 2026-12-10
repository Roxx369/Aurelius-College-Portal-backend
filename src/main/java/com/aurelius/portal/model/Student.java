package com.aurelius.portal.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @Column(name = "student_id", nullable = false, unique = true)
    private String studentId;

    @NotBlank(message = "Student name is required")
    @Column(nullable = false)
    private String name;

    @Column(name = "initials", length = 4)
    private String initials;

    @NotBlank(message = "Department is required")
    @Column(nullable = false)
    private String department;

    @NotBlank(message = "Academic year is required")
    @Column(name = "academic_year", nullable = false)
    private String year;

    @NotNull(message = "GPA is required")
    @DecimalMin(value = "0.00", message = "GPA cannot be negative")
    @DecimalMax(value = "4.00", message = "GPA cannot exceed 4.00")
    @Column(precision = 3, scale = 2, nullable = false)
    private BigDecimal gpa;

    @Column(name = "attendance_rate", nullable = false)
    private Integer attendance;

    @Column(nullable = false)
    private String status; // active, warning, at-risk

    public Student() {}

    public Student(String studentId, String name, String department, String year, BigDecimal gpa, Integer attendance, String status) {
        this.studentId = studentId;
        this.name = name;
        this.department = department;
        this.year = year;
        this.gpa = gpa;
        this.attendance = attendance;
        this.status = status;
        this.initials = generateInitials(name);
    }

    public static String generateInitials(String fullName) {
        if (fullName == null || fullName.isBlank()) return "ST";
        String[] parts = fullName.trim().split("\\s+");
        if (parts.length == 1) return parts[0].substring(0, Math.min(2, parts[0].length())).toUpperCase();
        return (parts[0].substring(0, 1) + parts[parts.length - 1].substring(0, 1)).toUpperCase();
    }

    @PrePersist
    @PreUpdate
    public void ensureInitials() {
        if (this.initials == null || this.initials.isBlank()) {
            this.initials = generateInitials(this.name);
        }
    }

    // Getters and Setters
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public String getName() { return name; }
    public void setName(String name) { 
        this.name = name; 
        this.initials = generateInitials(name);
    }

    public String getInitials() { return initials; }
    public void setInitials(String initials) { this.initials = initials; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getYear() { return year; }
    public void setYear(String year) { this.year = year; }

    public BigDecimal getGpa() { return gpa; }
    public void setGpa(BigDecimal gpa) { this.gpa = gpa; }

    public Integer getAttendance() { return attendance; }
    public void setAttendance(Integer attendance) { this.attendance = attendance; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
