package com.aurelius.portal.model;

import jakarta.persistence.*;

@Entity
@Table(name = "notifications")
public class NotificationItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String description;

    @Column(name = "time_ago", nullable = false)
    private String timeAgo;

    @Column(nullable = false)
    private boolean unread = true;

    public NotificationItem() {}

    public NotificationItem(String title, String description, String timeAgo, boolean unread) {
        this.title = title;
        this.description = description;
        this.timeAgo = timeAgo;
        this.unread = unread;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getTimeAgo() { return timeAgo; }
    public void setTimeAgo(String timeAgo) { this.timeAgo = timeAgo; }

    public boolean isUnread() { return unread; }
    public void setUnread(boolean unread) { this.unread = unread; }
}
