package com.aurelius.portal.controller;

import com.aurelius.portal.dto.ApiResponse;
import com.aurelius.portal.model.Course;
import com.aurelius.portal.service.CourseService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Course>>> getAllCourses(
            @RequestParam(required = false) String department,
            @RequestParam(required = false) String search) {
        if (search != null && !search.isBlank()) {
            return ResponseEntity.ok(ApiResponse.ok(courseService.searchCourses(search)));
        }
        if (department != null && !department.isBlank() && !"All".equalsIgnoreCase(department)) {
            return ResponseEntity.ok(ApiResponse.ok(courseService.getCoursesByDepartment(department)));
        }
        return ResponseEntity.ok(ApiResponse.ok(courseService.getAllCourses()));
    }

    @GetMapping("/{code}")
    public ResponseEntity<ApiResponse<Course>> getCourseByCode(@PathVariable String code) {
        return courseService.getCourseByCode(code.toUpperCase())
                .map(c -> ResponseEntity.ok(ApiResponse.ok(c)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Course>> createCourse(@Valid @RequestBody Course course) {
        Course created = courseService.saveCourse(course);
        return ResponseEntity.ok(ApiResponse.ok("Course created successfully", created));
    }

    @PutMapping("/{code}")
    public ResponseEntity<ApiResponse<Course>> updateCourse(@PathVariable String code, @Valid @RequestBody Course course) {
        try {
            Course updated = courseService.updateCourse(code.toUpperCase(), course);
            return ResponseEntity.ok(ApiResponse.ok("Course updated successfully", updated));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    @DeleteMapping("/{code}")
    public ResponseEntity<ApiResponse<Void>> deleteCourse(@PathVariable String code) {
        courseService.deleteCourse(code.toUpperCase());
        return ResponseEntity.ok(ApiResponse.ok("Course deleted successfully", null));
    }
}
