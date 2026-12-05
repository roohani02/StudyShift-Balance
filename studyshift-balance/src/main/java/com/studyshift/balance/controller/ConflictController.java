package com.studyshift.balance.controller;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.studyshift.balance.dto.ConflictResponse;
import com.studyshift.balance.service.ConflictDetectionService;

@RestController
@RequestMapping("/api/conflicts")
public class ConflictController {

    private final ConflictDetectionService conflictService;

    public ConflictController(
            ConflictDetectionService conflictService) {

        this.conflictService = conflictService;
    }

    // Retrieve all schedule conflicts

    @GetMapping
    public List<ConflictResponse> getConflicts(
            Authentication authentication) {

        return conflictService.detectConflicts(
                authentication.getName());
    }
}