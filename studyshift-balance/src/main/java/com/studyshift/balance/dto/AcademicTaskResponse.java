package com.studyshift.balance.dto;

import java.time.LocalDate;
import java.time.LocalTime;

import com.studyshift.balance.model.AcademicTask;
import com.studyshift.balance.model.AcademicTask.TaskType;
import com.studyshift.balance.model.AcademicTask.Priority;

public class AcademicTaskResponse {

    private Long id;
    private TaskType taskType;
    private String courseName;
    private String title;
    private String description;
    private LocalDate dueDate;
    private LocalTime startTime;
    private LocalTime endTime;
    private Priority priority;

    public AcademicTaskResponse(AcademicTask task) {

        this.id = task.getId();
        this.taskType = task.getTaskType();
        this.courseName = task.getCourseName();
        this.title = task.getTitle();
        this.description = task.getDescription();
        this.dueDate = task.getDueDate();
        this.startTime = task.getStartTime();
        this.endTime = task.getEndTime();
        this.priority = task.getPriority();
    }

    public Long getId() {
        return id;
    }

    public TaskType getTaskType() {
        return taskType;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public Priority getPriority() {
        return priority;
    }
}