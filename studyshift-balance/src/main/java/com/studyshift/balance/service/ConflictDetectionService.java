package com.studyshift.balance.service;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.studyshift.balance.dto.ScheduleItemResponse;
import com.studyshift.balance.dto.ConflictResponse;

@Service
public class ConflictDetectionService {

    private final CombinedScheduleService scheduleService;

    public ConflictDetectionService(
            CombinedScheduleService scheduleService) {

        this.scheduleService = scheduleService;
    }

    // Detect schedule conflicts

    public List<ConflictResponse> detectConflicts(String email) {

        List<ScheduleItemResponse> schedule =
                scheduleService.getCombinedSchedule(email);

        List<ConflictResponse> conflicts = new ArrayList<>();

        for (int i = 0; i < schedule.size(); i++) {

            ScheduleItemResponse first = schedule.get(i);

            if (!isTimedCommitment(first)) {
                continue;
            }

            for (int j = i + 1; j < schedule.size(); j++) {

                ScheduleItemResponse second = schedule.get(j);

                if (!isTimedCommitment(second)) {
                    continue;
                }

                // Check whether both items are on the same date

                if (!first.getDate().equals(second.getDate())) {
                    continue;
                }

                LocalTime firstStart = first.getStartTime();
                LocalTime firstEnd = first.getEndTime();

                LocalTime secondStart = second.getStartTime();
                LocalTime secondEnd = second.getEndTime();

                // Check for overlapping timings

                if (firstStart.isBefore(secondEnd)
                        && secondStart.isBefore(firstEnd)) {

                    LocalTime overlapStart =
                            firstStart.isAfter(secondStart)
                                ? firstStart : secondStart;

                    LocalTime overlapEnd =
                            firstEnd.isBefore(secondEnd)
                                ? firstEnd : secondEnd;

                    String message =
                            "Schedule conflict between "
                            + first.getTitle()
                            + " and "
                            + second.getTitle();

                    conflicts.add(new ConflictResponse(
                            first,
                            second,
                            first.getDate(),
                            overlapStart,
                            overlapEnd,
                            message
                    ));
                }
            }
        }

        return conflicts;
    }

    // Check whether an item has a valid time interval

    private boolean isTimedCommitment(
            ScheduleItemResponse item) {

        return !"ASSIGNMENT".equals(item.getType())
                && item.getStartTime() != null
                && item.getEndTime() != null
                && item.getEndTime().isAfter(
                        item.getStartTime());
    }
}