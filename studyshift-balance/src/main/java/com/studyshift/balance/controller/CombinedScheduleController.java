package com.studyshift.balance.controller;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.studyshift.balance.dto.ScheduleItemResponse;
import com.studyshift.balance.service.CombinedScheduleService;

@RestController
@RequestMapping("/api/schedule")
public class CombinedScheduleController {

    private final CombinedScheduleService scheduleService;

    public CombinedScheduleController(
            CombinedScheduleService scheduleService) {

        this.scheduleService = scheduleService;
    }

    // Retrieve combined academic and work schedule

    @GetMapping
    public List<ScheduleItemResponse> getCombinedSchedule(
            Authentication authentication) {

        return scheduleService.getCombinedSchedule(
                authentication.getName());
    }
}