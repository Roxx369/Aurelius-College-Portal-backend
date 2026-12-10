package com.aurelius.portal.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "courses")
public class Course {

    @Id
    @Column(name = "code", nullable = false, unique = true)
    private String code; // e.g. CS401

    @NotBlank(message = "Course title is required")
    @Column(nullable = false)
    private String title;

    @NotBlank(message = "Credits value is required")
    @Column(nullable = false)
    private String credits; // e.g. 3 cr

    @NotBlank(message = "Instructor is required")
    @Column(nullable = false)
    private String instructor;

    @NotNull(message = "Enrolled count is required")
    @Column(nullable = false)
    private Integer enrolled;

    @NotBlank(message = "Schedule is required")
    @Column(nullable = false)
    private String schedule;

    @NotBlank(message = "Department is required")
    @Column(nullable = false)
    private String department;

    @Column(name = "badge_class")
    private String badgeClass;

    public Course() {}

    public Course(String code, String title, String credits, String instructor, Integer enrolled, String schedule, String department) {
        this.code = code;
        this.title = title;
        this.credits = credits;
        this.instructor = instructor;
        this.enrolled = enrolled;
        this.schedule = schedule;
        this.department = department;
        this.badgeClass = resolveBadgeClass(department);
    }

    public static String resolveBadgeClass(String department) {
        if (department == null) return "badge-category";
        return switch (department) {
            case "Computer Science" -> "badge-dept-cs";
            case "Engineering" -> "badge-dept-eng";
            case "Business" -> "badge-dept-bus";
            case "Sciences" -> "badge-dept-sci";
            case "Humanities" -> "badge-dept-hum";
            case "Medicine" -> "badge-dept-med";
            default -> "badge-category";
        };
    }

    @PrePersist
    @PreUpdate
    public void ensureBadgeClass() {
        if (this.badgeClass == null || this.badgeClass.isBlank()) {
            this.badgeClass = resolveBadgeClass(this.department);
        }
    }

    // Getters and Setters
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getCredits() { return credits; }
    public void setCredits(String credits) { this.credits = credits; }

    public String getInstructor() { return instructor; }
    public void setInstructor(String instructor) { this.instructor = instructor; }

    public Integer getEnrolled() { return enrolled; }
    public void setEnrolled(Integer enrolled) { this.enrolled = enrolled; }

    public String getSchedule() { return schedule; }
    public void setSchedule(String schedule) { this.schedule = schedule; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { 
        this.department = department; 
        this.badgeClass = resolveBadgeClass(department);
    }

    public String getBadgeClass() { return badgeClass; }
    public void setBadgeClass(String badgeClass) { this.badgeClass = badgeClass; }
}
