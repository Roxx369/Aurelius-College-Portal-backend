package com.aurelius.portal.model;

import jakarta.persistence.*;

@Entity
@Table(name = "schedule_items")
public class ScheduleItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "day_of_week", nullable = false)
    private String day; // Monday, Tuesday, etc.

    @Column(name = "time_slot", nullable = false)
    private String time; // e.g. "09:00 - 10:30"

    @Column(name = "course_code", nullable = false)
    private String code;

    @Column(name = "course_name", nullable = false)
    private String name;

    @Column(nullable = false)
    private String room;

    @Column(nullable = false)
    private String instructor;

    public ScheduleItem() {}

    public ScheduleItem(String day, String time, String code, String name, String room, String instructor) {
        this.day = day;
        this.time = time;
        this.code = code;
        this.name = name;
        this.room = room;
        this.instructor = instructor;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getDay() { return day; }
    public void setDay(String day) { this.day = day; }

    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getRoom() { return room; }
    public void setRoom(String room) { this.room = room; }

    public String getInstructor() { return instructor; }
    public void setInstructor(String instructor) { this.instructor = instructor; }
}
