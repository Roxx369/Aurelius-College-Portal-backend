package com.aurelius.portal.service;

import com.aurelius.portal.model.Course;
import com.aurelius.portal.repository.CourseRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Optional<Course> getCourseByCode(String code) {
        return courseRepository.findById(code);
    }

    public List<Course> searchCourses(String query) {
        if (query == null || query.isBlank()) {
            return courseRepository.findAll();
        }
        return courseRepository.searchCourses(query.trim());
    }

    public List<Course> getCoursesByDepartment(String department) {
        if (department == null || department.isBlank() || "All".equalsIgnoreCase(department)) {
            return courseRepository.findAll();
        }
        return courseRepository.findByDepartment(department);
    }

    public Course saveCourse(Course course) {
        if (course.getCode() != null) {
            course.setCode(course.getCode().toUpperCase().trim());
        }
        return courseRepository.save(course);
    }

    public Course updateCourse(String code, Course updatedData) {
        return courseRepository.findById(code).map(existing -> {
            existing.setTitle(updatedData.getTitle());
            existing.setCredits(updatedData.getCredits());
            existing.setInstructor(updatedData.getInstructor());
            existing.setEnrolled(updatedData.getEnrolled());
            existing.setSchedule(updatedData.getSchedule());
            existing.setDepartment(updatedData.getDepartment());
            return courseRepository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Course not found with Code: " + code));
    }

    public void deleteCourse(String code) {
        courseRepository.deleteById(code);
    }

    public long getTotalCount() {
        return courseRepository.count();
    }
}
