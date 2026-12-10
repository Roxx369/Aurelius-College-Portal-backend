package com.aurelius.portal.controller;

import com.aurelius.portal.dto.ApiResponse;
import com.aurelius.portal.model.ScheduleItem;
import com.aurelius.portal.repository.ScheduleRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/schedule")
public class ScheduleController {

    private final ScheduleRepository scheduleRepository;

    public ScheduleController(ScheduleRepository scheduleRepository) {
        this.scheduleRepository = scheduleRepository;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ScheduleItem>>> getSchedule() {
        return ResponseEntity.ok(ApiResponse.ok(scheduleRepository.findAll()));
    }
}
