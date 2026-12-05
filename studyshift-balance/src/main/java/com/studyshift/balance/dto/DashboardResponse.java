package com.studyshift.balance.dto;

import java.util.List;

public class DashboardResponse {

    private String studentName;
    private String email;

    private int upcomingClasses;
    private int upcomingWorkShifts;
    private int upcomingAssignments;
    private int upcomingExams;
    private int totalConflicts;

    private List<ScheduleItemResponse> upcomingSchedule;

    private List<ScheduleItemResponse> highPriorityTasks;

    private List<ConflictResponse> conflicts;

    private WorkloadResponse workload;

    public DashboardResponse(
            String studentName,
            String email,
            int upcomingClasses,
            int upcomingWorkShifts,
            int upcomingAssignments,
            int upcomingExams,
            List<ScheduleItemResponse> upcomingSchedule,
            List<ScheduleItemResponse> highPriorityTasks,
            List<ConflictResponse> conflicts,
            WorkloadResponse workload) {

        this.studentName = studentName;
        this.email = email;

        this.upcomingClasses = upcomingClasses;
        this.upcomingWorkShifts = upcomingWorkShifts;
        this.upcomingAssignments = upcomingAssignments;
        this.upcomingExams = upcomingExams;

        this.upcomingSchedule = upcomingSchedule;
        this.highPriorityTasks = highPriorityTasks;

        this.conflicts = conflicts;
        this.totalConflicts = conflicts.size();

        this.workload = workload;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getEmail() {
        return email;
    }

    public int getUpcomingClasses() {
        return upcomingClasses;
    }

    public int getUpcomingWorkShifts() {
        return upcomingWorkShifts;
    }

    public int getUpcomingAssignments() {
        return upcomingAssignments;
    }

    public int getUpcomingExams() {
        return upcomingExams;
    }

    public int getTotalConflicts() {
        return totalConflicts;
    }

    public List<ScheduleItemResponse> getUpcomingSchedule() {
        return upcomingSchedule;
    }

    public List<ScheduleItemResponse> getHighPriorityTasks() {
        return highPriorityTasks;
    }

    public List<ConflictResponse> getConflicts() {
        return conflicts;
    }

    public WorkloadResponse getWorkload() {
        return workload;
    }
}