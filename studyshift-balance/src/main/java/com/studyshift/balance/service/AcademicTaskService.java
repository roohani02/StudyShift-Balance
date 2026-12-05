package com.studyshift.balance.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import com.studyshift.balance.model.User;
import com.studyshift.balance.model.AcademicTask;
import com.studyshift.balance.model.AcademicTask.Priority;
import com.studyshift.balance.model.AcademicTask.TaskType;

import com.studyshift.balance.repository.UserRepository;
import com.studyshift.balance.repository.AcademicTaskRepository;

import com.studyshift.balance.dto.AcademicTaskRequest;
import com.studyshift.balance.dto.AcademicTaskResponse;

@Service
@Transactional
public class AcademicTaskService {

    private final AcademicTaskRepository taskRepository;
    private final UserRepository userRepository;

    public AcademicTaskService(
            AcademicTaskRepository taskRepository,
            UserRepository userRepository) {

        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    // Find the logged-in student

    private User getUser(String email) {

        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                    new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED,
                        "User not found"));
    }

    // Validate academic task timings

    private void validateTime(AcademicTaskRequest request) {

        if (request.getTaskType() == TaskType.ASSIGNMENT
                && request.getEndTime() != null) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Assignments do not require an end time");
        }

        if (request.getEndTime() != null) {

            if (request.getStartTime() == null) {

                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Start time is required when end time is provided");
            }

            if (!request.getEndTime()
                    .isAfter(request.getStartTime())) {

                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "End time must be after start time");
            }
        }
    }

    // Copy request information into the entity

    private void setTaskDetails(
            AcademicTask task,
            AcademicTaskRequest request) {

        task.setTaskType(request.getTaskType());
        task.setCourseName(request.getCourseName());
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setDueDate(request.getDueDate());
        task.setStartTime(request.getStartTime());
        task.setEndTime(request.getEndTime());
        task.setPriority(request.getPriority());
    }

    // Add a new assignment or exam

    public AcademicTaskResponse addTask(
            String email, AcademicTaskRequest request) {

        User user = getUser(email);

        validateTime(request);

        AcademicTask task = new AcademicTask();

        setTaskDetails(task, request);
        task.setUser(user);

        return new AcademicTaskResponse(
                taskRepository.save(task));
    }

    // View all academic tasks

    public List<AcademicTaskResponse> getAllTasks(
            String email) {

        User user = getUser(email);

        return taskRepository
                .findByUserIdOrderByDueDateAscStartTimeAsc(
                        user.getId())
                .stream()
                .map(AcademicTaskResponse::new)
                .toList();
    }

    // View an individual academic task

    public AcademicTaskResponse getTask(
            String email, Long id) {

        User user = getUser(email);

        AcademicTask task = taskRepository
                .findByIdAndUserId(id, user.getId())
                .orElseThrow(() ->
                    new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Academic task not found"));

        return new AcademicTaskResponse(task);
    }

    // Update an academic task

    public AcademicTaskResponse updateTask(
            String email, Long id,
            AcademicTaskRequest request) {

        User user = getUser(email);

        AcademicTask task = taskRepository
                .findByIdAndUserId(id, user.getId())
                .orElseThrow(() ->
                    new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Academic task not found"));

        validateTime(request);

        setTaskDetails(task, request);

        return new AcademicTaskResponse(
                taskRepository.save(task));
    }

    // Delete an academic task

    public void deleteTask(String email, Long id) {

        User user = getUser(email);

        AcademicTask task = taskRepository
                .findByIdAndUserId(id, user.getId())
                .orElseThrow(() ->
                    new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Academic task not found"));

        taskRepository.delete(task);
    }

    // Retrieve tasks by priority

    public List<AcademicTaskResponse> getTasksByPriority(
            String email, Priority priority) {

        User user = getUser(email);

        return taskRepository
                .findByUserIdAndPriorityOrderByDueDateAsc(
                        user.getId(), priority)
                .stream()
                .map(AcademicTaskResponse::new)
                .toList();
    }
}