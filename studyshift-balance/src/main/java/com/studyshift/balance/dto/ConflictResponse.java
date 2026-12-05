package com.studyshift.balance.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class ConflictResponse {

    private ScheduleItemResponse firstItem;
    private ScheduleItemResponse secondItem;

    private LocalDate date;
    private LocalTime overlapStart;
    private LocalTime overlapEnd;

    private String message;

    public ConflictResponse(
            ScheduleItemResponse firstItem,
            ScheduleItemResponse secondItem,
            LocalDate date,
            LocalTime overlapStart,
            LocalTime overlapEnd,
            String message) {

        this.firstItem = firstItem;
        this.secondItem = secondItem;
        this.date = date;
        this.overlapStart = overlapStart;
        this.overlapEnd = overlapEnd;
        this.message = message;
    }

    public ScheduleItemResponse getFirstItem() {
        return firstItem;
    }

    public ScheduleItemResponse getSecondItem() {
        return secondItem;
    }

    public LocalDate getDate() {
        return date;
    }

    public LocalTime getOverlapStart() {
        return overlapStart;
    }

    public LocalTime getOverlapEnd() {
        return overlapEnd;
    }

    public String getMessage() {
        return message;
    }
}