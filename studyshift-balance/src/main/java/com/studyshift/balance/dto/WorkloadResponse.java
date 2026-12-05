package com.studyshift.balance.dto;

import java.time.LocalDate;

public class WorkloadResponse {

    private LocalDate startDate;
    private LocalDate endDate;

    private int totalClasses;
    private int totalWorkShifts;
    private int totalAssignments;
    private int totalExams;
    private int totalCommitments;

    private double classHours;
    private double workHours;
    private double examHours;

    private double workloadScore;
    private String workloadLevel;
    private String message;

    public WorkloadResponse(
            LocalDate startDate,
            LocalDate endDate,
            int totalClasses,
            int totalWorkShifts,
            int totalAssignments,
            int totalExams,
            double classHours,
            double workHours,
            double examHours,
            double workloadScore,
            String workloadLevel,
            String message) {

        this.startDate = startDate;
        this.endDate = endDate;
        this.totalClasses = totalClasses;
        this.totalWorkShifts = totalWorkShifts;
        this.totalAssignments = totalAssignments;
        this.totalExams = totalExams;

        this.totalCommitments = totalClasses
                + totalWorkShifts
                + totalAssignments
                + totalExams;

        this.classHours = classHours;
        this.workHours = workHours;
        this.examHours = examHours;
        this.workloadScore = workloadScore;
        this.workloadLevel = workloadLevel;
        this.message = message;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public int getTotalClasses() {
        return totalClasses;
    }

    public int getTotalWorkShifts() {
        return totalWorkShifts;
    }

    public int getTotalAssignments() {
        return totalAssignments;
    }

    public int getTotalExams() {
        return totalExams;
    }

    public int getTotalCommitments() {
        return totalCommitments;
    }

    public double getClassHours() {
        return classHours;
    }

    public double getWorkHours() {
        return workHours;
    }

    public double getExamHours() {
        return examHours;
    }

    public double getWorkloadScore() {
        return workloadScore;
    }

    public String getWorkloadLevel() {
        return workloadLevel;
    }

    public String getMessage() {
        return message;
    }
}