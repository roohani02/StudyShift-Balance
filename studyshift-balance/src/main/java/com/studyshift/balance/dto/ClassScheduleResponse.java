package com.studyshift.balance.dto;

import java.time.LocalDate;
import java.time.LocalTime;

import com.studyshift.balance.model.ClassSchedule;

public class ClassScheduleResponse {

    private Long id;
    private String courseName;
    private LocalDate classDate;
    private LocalTime startTime;
    private LocalTime endTime;
    private String location;

    public ClassScheduleResponse(ClassSchedule schedule) {

        this.id = schedule.getId();
        this.courseName = schedule.getCourseName();
        this.classDate = schedule.getClassDate();
        this.startTime = schedule.getStartTime();
        this.endTime = schedule.getEndTime();
        this.location = schedule.getLocation();
    }

    public Long getId() {
        return id;
    }

    public String getCourseName() {
        return courseName;
    }

    public LocalDate getClassDate() {
        return classDate;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public String getLocation() {
        return location;
    }
}