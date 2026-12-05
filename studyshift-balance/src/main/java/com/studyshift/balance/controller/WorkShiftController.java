package com.studyshift.balance.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import com.studyshift.balance.dto.WorkShiftRequest;
import com.studyshift.balance.dto.WorkShiftResponse;
import com.studyshift.balance.service.WorkShiftService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/work-shifts")
public class WorkShiftController {

    private final WorkShiftService workShiftService;

    public WorkShiftController(
            WorkShiftService workShiftService) {

        this.workShiftService = workShiftService;
    }

    // Add a new work shift

    @PostMapping
    public ResponseEntity<WorkShiftResponse> addShift(
            @Valid @RequestBody WorkShiftRequest request,
            Authentication authentication) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(workShiftService.addShift(
                        authentication.getName(), request));
    }

    // View all work shifts

    @GetMapping
    public List<WorkShiftResponse> getAllShifts(
            Authentication authentication) {

        return workShiftService.getAllShifts(
                authentication.getName());
    }

    // View an individual work shift

    @GetMapping("/{id}")
    public WorkShiftResponse getShift(
            @PathVariable Long id,
            Authentication authentication) {

        return workShiftService.getShift(
                authentication.getName(), id);
    }

    // Update an existing work shift

    @PutMapping("/{id}")
    public WorkShiftResponse updateShift(
            @PathVariable Long id,
            @Valid @RequestBody WorkShiftRequest request,
            Authentication authentication) {

        return workShiftService.updateShift(
                authentication.getName(), id, request);
    }

    // Delete an existing work shift

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteShift(
            @PathVariable Long id,
            Authentication authentication) {

        workShiftService.deleteShift(
                authentication.getName(), id);

        return ResponseEntity.ok(
                Map.of("message",
                        "Work shift deleted successfully!"));
    }

    // Handle service errors

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<?> handleErrors(
            ResponseStatusException ex) {

        return ResponseEntity.status(ex.getStatusCode())
                .body(Map.of("message", ex.getReason()));
    }
}