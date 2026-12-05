package com.studyshift.balance.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import com.studyshift.balance.model.User;
import com.studyshift.balance.model.WorkShift;

import com.studyshift.balance.repository.UserRepository;
import com.studyshift.balance.repository.WorkShiftRepository;

import com.studyshift.balance.dto.WorkShiftRequest;
import com.studyshift.balance.dto.WorkShiftResponse;

@Service
@Transactional
public class WorkShiftService {

    private final WorkShiftRepository workShiftRepository;
    private final UserRepository userRepository;

    public WorkShiftService(
            WorkShiftRepository workShiftRepository,
            UserRepository userRepository) {

        this.workShiftRepository = workShiftRepository;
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

    // Validate work shift timings

    private void validateTime(WorkShiftRequest request) {

        if (!request.getEndTime().isAfter(request.getStartTime())) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "End time must be after start time");
        }
    }

    // Add a new work shift

    public WorkShiftResponse addShift(
            String email, WorkShiftRequest request) {

        User user = getUser(email);

        validateTime(request);

        WorkShift shift = new WorkShift();

        shift.setWorkplaceName(request.getWorkplaceName());
        shift.setShiftDate(request.getShiftDate());
        shift.setStartTime(request.getStartTime());
        shift.setEndTime(request.getEndTime());
        shift.setJobRole(request.getJobRole());
        shift.setNotes(request.getNotes());
        shift.setUser(user);

        return new WorkShiftResponse(
                workShiftRepository.save(shift));
    }

    // View all work shifts

    public List<WorkShiftResponse> getAllShifts(String email) {

        User user = getUser(email);

        return workShiftRepository
                .findByUserIdOrderByShiftDateAscStartTimeAsc(
                        user.getId())
                .stream()
                .map(WorkShiftResponse::new)
                .toList();
    }

    // View an individual work shift

    public WorkShiftResponse getShift(
            String email, Long id) {

        User user = getUser(email);

        WorkShift shift = workShiftRepository
                .findByIdAndUserId(id, user.getId())
                .orElseThrow(() ->
                    new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Work shift not found"));

        return new WorkShiftResponse(shift);
    }

    // Update an existing work shift

    public WorkShiftResponse updateShift(
            String email, Long id,
            WorkShiftRequest request) {

        User user = getUser(email);

        WorkShift shift = workShiftRepository
                .findByIdAndUserId(id, user.getId())
                .orElseThrow(() ->
                    new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Work shift not found"));

        validateTime(request);

        shift.setWorkplaceName(request.getWorkplaceName());
        shift.setShiftDate(request.getShiftDate());
        shift.setStartTime(request.getStartTime());
        shift.setEndTime(request.getEndTime());
        shift.setJobRole(request.getJobRole());
        shift.setNotes(request.getNotes());

        return new WorkShiftResponse(
                workShiftRepository.save(shift));
    }

    // Delete an existing work shift

    public void deleteShift(String email, Long id) {

        User user = getUser(email);

        WorkShift shift = workShiftRepository
                .findByIdAndUserId(id, user.getId())
                .orElseThrow(() ->
                    new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Work shift not found"));

        workShiftRepository.delete(shift);
    }
}