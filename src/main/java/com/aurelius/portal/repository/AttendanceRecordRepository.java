package com.aurelius.portal.repository;

import com.aurelius.portal.model.AttendanceRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AttendanceRecordRepository extends JpaRepository<AttendanceRecord, Long> {

    List<AttendanceRecord> findByCourseCode(String courseCode);

    List<AttendanceRecord> findByStudentId(String studentId);

    void deleteByCourseCode(String courseCode);
}
