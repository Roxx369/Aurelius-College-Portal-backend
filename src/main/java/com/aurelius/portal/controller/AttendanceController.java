package com.aurelius.portal.controller;

import com.aurelius.portal.dto.ApiResponse;
import com.aurelius.portal.dto.AttendanceOverviewDTO;
import com.aurelius.portal.model.AttendanceRecord;
import com.aurelius.portal.service.AttendanceService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    private final AttendanceService attendanceService;

    public AttendanceController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<AttendanceOverviewDTO>> getAttendanceOverview(
            @RequestParam(required = false, defaultValue = "CS401") String course) {
        AttendanceOverviewDTO overview = attendanceService.getCourseAttendanceOverview(course);
        return ResponseEntity.ok(ApiResponse.ok(overview));
    }

    @GetMapping("/{courseCode}")
    public ResponseEntity<ApiResponse<AttendanceOverviewDTO>> getCourseAttendance(@PathVariable String courseCode) {
        AttendanceOverviewDTO overview = attendanceService.getCourseAttendanceOverview(courseCode);
        return ResponseEntity.ok(ApiResponse.ok(overview));
    }

    @GetMapping("/{courseCode}/export")
    public ResponseEntity<byte[]> exportAttendanceCsv(@PathVariable String courseCode) {
        List<AttendanceRecord> records = attendanceService.getRecordsForCourse(courseCode.toUpperCase());
        StringBuilder sb = new StringBuilder();
        sb.append("Student Name,Present,Absent,Attendance Rate,Status\n");

        for (AttendanceRecord r : records) {
            sb.append(String.format("\"%s\",\"%d\",\"%d\",\"%s\",\"%s\"\n",
                    r.getStudentName(), r.getPresent(), r.getAbsent(), r.getRate(), r.getStatus()));
        }

        byte[] csvData = sb.toString().getBytes();

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=attendance-" + courseCode + ".csv")
                .contentType(MediaType.parseMediaType("text/csv"))
                .body(csvData);
    }
}
