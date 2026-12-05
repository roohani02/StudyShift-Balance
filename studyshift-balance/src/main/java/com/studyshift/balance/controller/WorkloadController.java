package com.studyshift.balance.controller;

import java.time.LocalDate;
import java.util.Map;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import com.studyshift.balance.dto.WorkloadResponse;
import com.studyshift.balance.service.WorkloadService;

@RestController
@RequestMapping("/api/workload")
public class WorkloadController {

    private final WorkloadService workloadService;

    public WorkloadController(
            WorkloadService workloadService) {

        this.workloadService = workloadService;
    }

    // Calculate workload for a selected period

    @GetMapping
    public WorkloadResponse getWorkload(

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate startDate,

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate endDate,

            Authentication authentication) {

        return workloadService.calculateWorkload(
                authentication.getName(),
                startDate,
                endDate);
    }

    // Handle invalid date ranges

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<?> handleErrors(
            ResponseStatusException ex) {

        return ResponseEntity.status(ex.getStatusCode())
                .body(Map.of("message", ex.getReason()));
    }
}