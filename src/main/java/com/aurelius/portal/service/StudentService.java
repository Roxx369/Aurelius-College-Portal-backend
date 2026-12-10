package com.aurelius.portal.service;

import com.aurelius.portal.model.Student;
import com.aurelius.portal.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Optional<Student> getStudentById(String studentId) {
        return studentRepository.findById(studentId);
    }

    public List<Student> filterAndSearch(String department, String query) {
        if ((department == null || department.isBlank() || "All".equalsIgnoreCase(department)) && 
            (query == null || query.isBlank())) {
            return studentRepository.findAll();
        }
        
        String safeDept = (department == null || department.isBlank()) ? "All" : department;
        String safeQuery = (query == null) ? "" : query.trim();

        return studentRepository.filterAndSearch(safeDept, safeQuery);
    }

    public Student saveStudent(Student student) {
        if (student.getStudentId() == null || student.getStudentId().isBlank()) {
            long count = studentRepository.count();
            student.setStudentId(String.format("STU%03d", count + 1));
        }
        return studentRepository.save(student);
    }

    public Student updateStudent(String studentId, Student updatedData) {
        return studentRepository.findById(studentId).map(existing -> {
            existing.setName(updatedData.getName());
            existing.setDepartment(updatedData.getDepartment());
            existing.setYear(updatedData.getYear());
            existing.setGpa(updatedData.getGpa());
            existing.setAttendance(updatedData.getAttendance());
            existing.setStatus(updatedData.getStatus());
            return studentRepository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Student not found with ID: " + studentId));
    }

    public void deleteStudent(String studentId) {
        studentRepository.deleteById(studentId);
    }

    public long getTotalCount() {
        return studentRepository.count();
    }
}
