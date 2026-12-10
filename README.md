# Aurelius College Portal — Java Spring Boot 3 Backend

Enterprise RESTful API backend and integrated static host for the **Aurelius College Management Portal**, built with **Spring Boot 3**, **Java 17/21**, **Spring Data JPA**, and **H2 In-Memory Database**.

---

## 🏛️ Architecture Overview

```
com.aurelius.portal
├── AureliusPortalApplication.java   # Spring Boot Main Entry
├── config/
│   ├── CorsConfig.java              # Cross-Origin Request Filter
│   └── DataInitializer.java        # Pre-seeds initial database with Figma records
├── controller/
│   ├── DashboardController.java     # GET /api/dashboard
│   ├── StudentController.java       # CRUD /api/students + CSV Export
│   ├── CourseController.java        # CRUD /api/courses
│   ├── AttendanceController.java    # GET /api/attendance + CSV Export
│   ├── AnnouncementController.java  # CRUD /api/announcements
│   ├── ScheduleController.java      # GET /api/schedule
│   └── NotificationController.java  # GET /api/notifications
├── model/
│   ├── Student.java                 # JPA Entity (STU001, GPA, attendance rate)
│   ├── Course.java                  # JPA Entity (CS401, credits, instructor)
│   ├── Announcement.java            # JPA Entity (priority, category, author)
│   ├── AttendanceRecord.java        # JPA Entity (present, absent, rate, status)
│   ├── ScheduleItem.java            # JPA Entity (day, time, room, instructor)
│   └── NotificationItem.java        # JPA Entity (unread, timestamps)
├── repository/
│   ├── StudentRepository.java
│   ├── CourseRepository.java
│   ├── AnnouncementRepository.java
│   ├── AttendanceRecordRepository.java
│   ├── ScheduleRepository.java
│   └── NotificationRepository.java
├── service/
│   ├── StudentService.java
│   ├── CourseService.java
│   ├── AnnouncementService.java
│   ├── AttendanceService.java
│   └── DashboardService.java
└── dto/
    ├── ApiResponse.java             # Generic envelope { success, message, data, timestamp }
    ├── DashboardDTO.java            # KPIs, enrollment trend, grade distribution
    └── AttendanceOverviewDTO.java   # Course summary metrics + weekly bar records
```

---

## 🚀 Getting Started & Running

### Prerequisites
- Java Development Kit (JDK 17 or higher)
- Maven 3.8+ (or Maven Wrapper)

### Running Locally with Maven

```bash
# Navigate to the backend directory
cd C:\Users\eldho\.gemini\antigravity\scratch\aurelius-college-portal-backend

# Run application
mvn spring-boot:run
```

Once started:
- **Interactive UI Portal**: [http://localhost:8080](http://localhost:8080)
- **H2 Database Console**: [http://localhost:8080/h2-console](http://localhost:8080/h2-console)
  - JDBC URL: `jdbc:h2:mem:aureliusdb`
  - Username: `sa`
  - Password: *(leave blank)*

---

## 📡 REST API Reference

### 1. Dashboard (`/api/dashboard`)
- `GET /api/dashboard` — Returns KPI counters, Enrollment Trend series, Grade Distribution donut slices, and Department Attendance averages.

### 2. Students (`/api/students`)
- `GET /api/students` — List all students (supports `?department=Computer%20Science&query=Arjun`)
- `GET /api/students/{id}` — Get student profile by ID
- `POST /api/students` — Enroll a new student
  ```json
  {
    "studentId": "STU009",
    "name": "David Miller",
    "department": "Computer Science",
    "year": "1st Year",
    "gpa": 3.85,
    "attendance": 95,
    "status": "active"
  }
  ```
- `PUT /api/students/{id}` — Update student profile
- `DELETE /api/students/{id}` — Remove student
- `GET /api/students/export` — Stream CSV file download of student roster

### 3. Courses (`/api/courses`)
- `GET /api/courses` — List courses (supports `?department=Engineering` and `?search=Algorithms`)
- `GET /api/courses/{code}` — Get course by code (`CS401`)
- `POST /api/courses` — Create new course
- `PUT /api/courses/{code}` — Update course
- `DELETE /api/courses/{code}` — Delete course

### 4. Attendance (`/api/attendance`)
- `GET /api/attendance?course=CS401` — Returns course statistics, 6-week trend data, and student records
- `GET /api/attendance/{courseCode}/export` — Download attendance records as CSV

### 5. Announcements (`/api/announcements`)
- `GET /api/announcements` — List announcements (supports `?category=Examinations`)
- `POST /api/announcements` — Publish new announcement
  ```json
  {
    "title": "Spring Registration Timeline",
    "priority": "high",
    "category": "Examinations",
    "author": "Academic Office",
    "content": "Course registration opens next Monday."
  }
  ```
- `PUT /api/announcements/{id}` — Update announcement
- `DELETE /api/announcements/{id}` — Delete announcement

### 6. Notifications & Schedule
- `GET /api/notifications` — Fetch all notifications
- `POST /api/notifications/mark-all-read` — Mark notifications as read
- `GET /api/schedule` — Master timetable
