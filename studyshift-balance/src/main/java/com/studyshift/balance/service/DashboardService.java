package com.studyshift.balance.service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.time.DayOfWeek;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjusters;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import com.studyshift.balance.model.User;
import com.studyshift.balance.repository.UserRepository;

import com.studyshift.balance.dto.DashboardResponse;
import com.studyshift.balance.dto.ScheduleItemResponse;
import com.studyshift.balance.dto.ConflictResponse;
import com.studyshift.balance.dto.WorkloadResponse;

@Service
@Transactional(readOnly = true)
public class DashboardService {

    private final UserRepository userRepository;
    private final CombinedScheduleService scheduleService;
    private final ConflictDetectionService conflictService;
    private final WorkloadService workloadService;

    public DashboardService(
            UserRepository userRepository,
            CombinedScheduleService scheduleService,
            ConflictDetectionService conflictService,
            WorkloadService workloadService) {

        this.userRepository = userRepository;
        this.scheduleService = scheduleService;
        this.conflictService = conflictService;
        this.workloadService = workloadService;
    }

    // Retrieve student dashboard

    public DashboardResponse getDashboard(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                    new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED,
                        "User not found"));

        LocalDateTime now = LocalDateTime.now(
                ZoneId.of("America/Vancouver"));

        LocalDate today = now.toLocalDate();

        // Retrieve combined schedule

        List<ScheduleItemResponse> schedule =
                scheduleService.getCombinedSchedule(email);

        // Filter upcoming commitments

        List<ScheduleItemResponse> upcomingSchedule =
                schedule.stream()
                    .filter(item -> isUpcoming(item, now))
                    .toList();

        // Count upcoming classes

        int upcomingClasses = (int) upcomingSchedule.stream()
                .filter(item -> "CLASS".equals(item.getType()))
                .count();

        // Count upcoming work shifts

        int upcomingWorkShifts = (int) upcomingSchedule.stream()
                .filter(item -> "WORK".equals(item.getType()))
                .count();

        // Count upcoming assignments

        int upcomingAssignments = (int) upcomingSchedule.stream()
                .filter(item -> "ASSIGNMENT".equals(item.getType()))
                .count();

        // Count upcoming examinations

        int upcomingExams = (int) upcomingSchedule.stream()
                .filter(item -> "EXAM".equals(item.getType()))
                .count();

        // Retrieve high-priority academic tasks

        List<ScheduleItemResponse> highPriorityTasks =
                upcomingSchedule.stream()
                    .filter(item ->
                        "HIGH".equals(item.getPriority()))
                    .toList();

        // Retrieve current and future conflicts

        List<ConflictResponse> conflicts =
                conflictService.detectConflicts(email)
                    .stream()
                    .filter(conflict ->
                        !LocalDateTime.of(
                            conflict.getDate(),
                            conflict.getOverlapEnd())
                            .isBefore(now))
                    .toList();

        // Calculate the current calendar week

        LocalDate startOfWeek = today.with(
                TemporalAdjusters.previousOrSame(
                        DayOfWeek.MONDAY));

        LocalDate endOfWeek = startOfWeek.plusDays(6);

        // Calculate weekly workload

        WorkloadResponse workload =
                workloadService.calculateWorkload(
                        email,
                        startOfWeek,
                        endOfWeek);

        // Return complete dashboard information

        return new DashboardResponse(
                user.getName(),
                user.getEmail(),
                upcomingClasses,
                upcomingWorkShifts,
                upcomingAssignments,
                upcomingExams,
                upcomingSchedule,
                highPriorityTasks,
                conflicts,
                workload
        );
    }

    // Check whether a commitment is upcoming or ongoing

    private boolean isUpcoming(
            ScheduleItemResponse item,
            LocalDateTime now) {

        LocalTime time = item.getEndTime();

        if (time == null) {
            time = item.getStartTime();
        }

        if (time == null) {
            time = LocalTime.MAX;
        }

        return !LocalDateTime.of(
                item.getDate(), time).isBefore(now);
    }
}