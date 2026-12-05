package com.studyshift.balance.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import com.studyshift.balance.dto.AcademicTaskRequest;
import com.studyshift.balance.dto.AcademicTaskResponse;
import com.studyshift.balance.model.AcademicTask.Priority;
import com.studyshift.balance.service.AcademicTaskService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/academic-tasks")
public class AcademicTaskController {

    private final AcademicTaskService taskService;

    public AcademicTaskController(
            AcademicTaskService taskService) {

        this.taskService = taskService;
    }

    // Add a new assignment or exam

    @PostMapping
    public ResponseEntity<AcademicTaskResponse> addTask(
            @Valid @RequestBody AcademicTaskRequest request,
            Authentication authentication) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(taskService.addTask(
                        authentication.getName(), request));
    }

    // View all academic tasks

    @GetMapping
    public List<AcademicTaskResponse> getAllTasks(
            Authentication authentication) {

        return taskService.getAllTasks(
                authentication.getName());
    }

    // View an individual academic task

    @GetMapping("/{id}")
    public AcademicTaskResponse getTask(
            @PathVariable Long id,
            Authentication authentication) {

        return taskService.getTask(
                authentication.getName(), id);
    }

    // Update an assignment or exam

    @PutMapping("/{id}")
    public AcademicTaskResponse updateTask(
            @PathVariable Long id,
            @Valid @RequestBody AcademicTaskRequest request,
            Authentication authentication) {

        return taskService.updateTask(
                authentication.getName(), id, request);
    }

    // Delete an academic task

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTask(
            @PathVariable Long id,
            Authentication authentication) {

        taskService.deleteTask(
                authentication.getName(), id);

        return ResponseEntity.ok(
                Map.of("message",
                        "Academic task deleted successfully!"));
    }

    // Filter academic tasks by priority

    @GetMapping("/priority/{priority}")
    public List<AcademicTaskResponse> getTasksByPriority(
            @PathVariable Priority priority,
            Authentication authentication) {

        return taskService.getTasksByPriority(
                authentication.getName(), priority);
    }

    // Handle service errors

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<?> handleErrors(
            ResponseStatusException ex) {

        return ResponseEntity.status(ex.getStatusCode())
                .body(Map.of("message", ex.getReason()));
    }
}