package com.studyshift.balance.dto;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import com.studyshift.balance.model.AcademicTask.TaskType;
import com.studyshift.balance.model.AcademicTask.Priority;

public class AcademicTaskRequest {

    @NotNull(message = "Task type is required")
    private TaskType taskType;

    @NotBlank(message = "Course name is required")
    @Size(max = 255)
    private String courseName;

    @NotBlank(message = "Task title is required")
    @Size(max = 255)
    private String title;

    @Size(max = 255)
    private String description;

    @NotNull(message = "Due date is required")
    private LocalDate dueDate;

    private LocalTime startTime;

    private LocalTime endTime;

    @NotNull(message = "Priority is required")
    private Priority priority = Priority.MEDIUM;

    public TaskType getTaskType() {
        return taskType;
    }

    public void setTaskType(TaskType taskType) {
        this.taskType = taskType;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }
}