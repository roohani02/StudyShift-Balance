package com.studyshift.balance.dto;

import java.time.LocalDate;
import java.time.LocalTime;

import com.studyshift.balance.model.WorkShift;

public class WorkShiftResponse {

    private Long id;
    private String workplaceName;
    private LocalDate shiftDate;
    private LocalTime startTime;
    private LocalTime endTime;
    private String jobRole;
    private String notes;

    public WorkShiftResponse(WorkShift shift) {

        this.id = shift.getId();
        this.workplaceName = shift.getWorkplaceName();
        this.shiftDate = shift.getShiftDate();
        this.startTime = shift.getStartTime();
        this.endTime = shift.getEndTime();
        this.jobRole = shift.getJobRole();
        this.notes = shift.getNotes();
    }

    public Long getId() {
        return id;
    }

    public String getWorkplaceName() {
        return workplaceName;
    }

    public LocalDate getShiftDate() {
        return shiftDate;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public String getJobRole() {
        return jobRole;
    }

    public String getNotes() {
        return notes;
    }
}