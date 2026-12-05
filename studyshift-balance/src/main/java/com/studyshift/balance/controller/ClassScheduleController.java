package com.studyshift.balance.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import com.studyshift.balance.dto.ClassScheduleRequest;
import com.studyshift.balance.dto.ClassScheduleResponse;
import com.studyshift.balance.service.ClassScheduleService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/classes")
public class ClassScheduleController {

    private final ClassScheduleService classService;

    public ClassScheduleController(
            ClassScheduleService classService) {

        this.classService = classService;
    }

    // Add a new class

    @PostMapping
    public ResponseEntity<ClassScheduleResponse> addClass(
            @Valid @RequestBody ClassScheduleRequest request,
            Authentication authentication) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(classService.addClass(
                        authentication.getName(), request));
    }

    // View all classes

    @GetMapping
    public List<ClassScheduleResponse> getAllClasses(
            Authentication authentication) {

        return classService.getAllClasses(
                authentication.getName());
    }

    // View a particular class

    @GetMapping("/{id}")
    public ClassScheduleResponse getClass(
            @PathVariable Long id,
            Authentication authentication) {

        return classService.getClass(
                authentication.getName(), id);
    }

    // Update a class

    @PutMapping("/{id}")
    public ClassScheduleResponse updateClass(
            @PathVariable Long id,
            @Valid @RequestBody ClassScheduleRequest request,
            Authentication authentication) {

        return classService.updateClass(
                authentication.getName(), id, request);
    }

    // Delete a class

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteClass(
            @PathVariable Long id,
            Authentication authentication) {

        classService.deleteClass(
                authentication.getName(), id);

        return ResponseEntity.ok(
                Map.of("message", "Class deleted successfully!"));
    }

    // Handle service errors

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<?> handleErrors(
            ResponseStatusException ex) {

        return ResponseEntity.status(ex.getStatusCode())
                .body(Map.of("message", ex.getReason()));
    }
}