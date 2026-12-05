package com.studyshift.balance.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.studyshift.balance.dto.DashboardResponse;
import com.studyshift.balance.service.DashboardService;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(
            DashboardService dashboardService) {

        this.dashboardService = dashboardService;
    }

    // Retrieve the logged-in student's dashboard

    @GetMapping
    public DashboardResponse getDashboard(
            Authentication authentication) {

        return dashboardService.getDashboard(
                authentication.getName());
    }
}