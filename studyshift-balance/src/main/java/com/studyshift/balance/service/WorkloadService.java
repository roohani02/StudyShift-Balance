package com.studyshift.balance.service;

import java.time.LocalDate;
import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import com.studyshift.balance.dto.ScheduleItemResponse;
import com.studyshift.balance.dto.WorkloadResponse;

@Service
public class WorkloadService {

    private final CombinedScheduleService scheduleService;

    public WorkloadService(
            CombinedScheduleService scheduleService) {

        this.scheduleService = scheduleService;
    }

    // Calculate workload for a selected period

    public WorkloadResponse calculateWorkload(
            String email,
            LocalDate startDate,
            LocalDate endDate) {

        // Validate selected dates

        if (startDate == null || endDate == null
                || endDate.isBefore(startDate)) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid date range");
        }

        List<ScheduleItemResponse> schedule =
                scheduleService.getCombinedSchedule(email);

        int totalClasses = 0;
        int totalWorkShifts = 0;
        int totalAssignments = 0;
        int totalExams = 0;

        double classHours = 0;
        double workHours = 0;
        double examHours = 0;

        // Process commitments within the selected period

        for (ScheduleItemResponse item : schedule) {

            if (item.getDate().isBefore(startDate)
                    || item.getDate().isAfter(endDate)) {

                continue;
            }

            double hours = calculateHours(item);

            switch (item.getType()) {

                case "CLASS":
                    totalClasses++;
                    classHours += hours;
                    break;

                case "WORK":
                    totalWorkShifts++;
                    workHours += hours;
                    break;

                case "ASSIGNMENT":
                    totalAssignments++;
                    break;

                case "EXAM":
                    totalExams++;
                    examHours += hours;
                    break;

                default:
                    break;
            }
        }

        // Calculate workload score

        double workloadScore =
                classHours
                + workHours
                + examHours
                + (totalAssignments * 3)
                + (totalExams * 2);

        // Adjust thresholds according to selected period

        long totalDays =
                ChronoUnit.DAYS.between(
                        startDate, endDate) + 1;

        double lowThreshold = 15.0 * totalDays / 7.0;

        double highThreshold = 30.0 * totalDays / 7.0;

        String workloadLevel;
        String message;

        if (workloadScore < lowThreshold) {

            workloadLevel = "LOW";

            message = "Your workload is currently low.";

        } else if (workloadScore < highThreshold) {

            workloadLevel = "MODERATE";

            message = "You have a moderate workload. "
                    + "Plan your responsibilities carefully.";

        } else {

            workloadLevel = "HIGH";

            message = "You have a high workload. "
                    + "Consider reviewing your schedule.";
        }

        return new WorkloadResponse(
                startDate,
                endDate,
                totalClasses,
                totalWorkShifts,
                totalAssignments,
                totalExams,
                round(classHours),
                round(workHours),
                round(examHours),
                round(workloadScore),
                workloadLevel,
                message
        );
    }

    // Calculate duration in hours

    private double calculateHours(
            ScheduleItemResponse item) {

        if (item.getStartTime() == null
                || item.getEndTime() == null) {

            return 0;
        }

        return Duration.between(
                item.getStartTime(),
                item.getEndTime()).toMinutes() / 60.0;
    }

    // Round values to two decimal places

    private double round(double value) {

        return Math.round(value * 100.0) / 100.0;
    }
}