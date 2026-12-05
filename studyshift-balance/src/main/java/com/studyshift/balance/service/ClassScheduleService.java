package com.studyshift.balance.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import com.studyshift.balance.model.User;
import com.studyshift.balance.model.ClassSchedule;

import com.studyshift.balance.repository.UserRepository;
import com.studyshift.balance.repository.ClassScheduleRepository;

import com.studyshift.balance.dto.ClassScheduleRequest;
import com.studyshift.balance.dto.ClassScheduleResponse;

@Service
@Transactional
public class ClassScheduleService {

    private final ClassScheduleRepository classRepository;
    private final UserRepository userRepository;

    public ClassScheduleService(
            ClassScheduleRepository classRepository,
            UserRepository userRepository) {

        this.classRepository = classRepository;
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

    // Validate class timings

    private void validateTime(ClassScheduleRequest request) {

        if (!request.getEndTime().isAfter(request.getStartTime())) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "End time must be after start time");
        }
    }

    // Add a new class

    public ClassScheduleResponse addClass(
            String email, ClassScheduleRequest request) {

        User user = getUser(email);

        validateTime(request);

        ClassSchedule schedule = new ClassSchedule();

        schedule.setCourseName(request.getCourseName());
        schedule.setClassDate(request.getClassDate());
        schedule.setStartTime(request.getStartTime());
        schedule.setEndTime(request.getEndTime());
        schedule.setLocation(request.getLocation());
        schedule.setUser(user);

        return new ClassScheduleResponse(
                classRepository.save(schedule));
    }

    // View all classes

    public List<ClassScheduleResponse> getAllClasses(String email) {

        User user = getUser(email);

        return classRepository
                .findByUserIdOrderByClassDateAscStartTimeAsc(
                        user.getId())
                .stream()
                .map(ClassScheduleResponse::new)
                .toList();
    }

    // View a particular class

    public ClassScheduleResponse getClass(
            String email, Long id) {

        User user = getUser(email);

        ClassSchedule schedule = classRepository
                .findByIdAndUserId(id, user.getId())
                .orElseThrow(() ->
                    new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Class not found"));

        return new ClassScheduleResponse(schedule);
    }

    // Update an existing class

    public ClassScheduleResponse updateClass(
            String email, Long id,
            ClassScheduleRequest request) {

        User user = getUser(email);

        ClassSchedule schedule = classRepository
                .findByIdAndUserId(id, user.getId())
                .orElseThrow(() ->
                    new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Class not found"));

        validateTime(request);

        schedule.setCourseName(request.getCourseName());
        schedule.setClassDate(request.getClassDate());
        schedule.setStartTime(request.getStartTime());
        schedule.setEndTime(request.getEndTime());
        schedule.setLocation(request.getLocation());

        return new ClassScheduleResponse(
                classRepository.save(schedule));
    }

    // Delete an existing class

    public void deleteClass(String email, Long id) {

        User user = getUser(email);

        ClassSchedule schedule = classRepository
                .findByIdAndUserId(id, user.getId())
                .orElseThrow(() ->
                    new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Class not found"));

        classRepository.delete(schedule);
    }
}