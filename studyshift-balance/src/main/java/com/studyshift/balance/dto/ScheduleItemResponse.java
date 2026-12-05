package com.studyshift.balance.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class ScheduleItemResponse {

    private Long id;
    private String type;
    private String title;
    private String description;
    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;
    private String priority;

    public ScheduleItemResponse(
            Long id,
            String type,
            String title,
            String description,
            LocalDate date,
            LocalTime startTime,
            LocalTime endTime,
            String priority) {

        this.id = id;
        this.type = type;
        this.title = title;
        this.description = description;
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
        this.priority = priority;
    }

    public Long getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public LocalDate getDate() {
        return date;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public String getPriority() {
        return priority;
    }
}