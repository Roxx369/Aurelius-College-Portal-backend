package com.aurelius.portal.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "announcements")
public class Announcement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title is required")
    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String priority; // high, medium, low

    @Column(nullable = false)
    private String category; // Examinations, Facilities, Events, Financial, Infrastructure

    @Column(name = "published_date", nullable = false)
    private String date;

    @Column(nullable = false)
    private String author;

    @Lob
    @Column(nullable = false, length = 2000)
    private String content;

    public Announcement() {}

    public Announcement(String title, String priority, String category, String date, String author, String content) {
        this.title = title;
        this.priority = priority;
        this.category = category;
        this.date = date;
        this.author = author;
        this.content = content;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}
