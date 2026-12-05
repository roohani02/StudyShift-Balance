package com.studyshift.balance.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;
import java.time.LocalTime;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import com.studyshift.balance.model.User;
import com.studyshift.balance.model.ClassSchedule;
import com.studyshift.balance.model.WorkShift;
import com.studyshift.balance.model.AcademicTask;

import com.studyshift.balance.repository.UserRepository;
import com.studyshift.balance.repository.ClassScheduleRepository;
import com.studyshift.balance.repository.WorkShiftRepository;
import com.studyshift.balance.repository.AcademicTaskRepository;

import com.studyshift.balance.dto.ScheduleItemResponse;

@Service
@Transactional(readOnly = true)
public class CombinedScheduleService {

    private final UserRepository userRepository;
    private final ClassScheduleRepository classRepository;
    private final WorkShiftRepository workShiftRepository;
    private final AcademicTaskRepository taskRepository;

    public CombinedScheduleService(
            UserRepository userRepository,
            ClassScheduleRepository classRepository,
            WorkShiftRepository workShiftRepository,
            AcademicTaskRepository taskRepository) {

        this.userRepository = userRepository;
        this.classRepository = classRepository;
        this.workShiftRepository = workShiftRepository;
        this.taskRepository = taskRepository;
    }

    // Find the logged-in student

    private User getUser(String email) {

        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                    new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED,
                        "User not found"));
    }

    // Retrieve the combined schedule

    public List<ScheduleItemResponse> getCombinedSchedule(
            String email) {

        User user = getUser(email);

        Long userId = user.getId();

        List<ScheduleItemResponse> schedule =
                new ArrayList<>();

        // Retrieve class schedules

        List<ClassSchedule> classes = classRepository
                .findByUserIdOrderByClassDateAscStartTimeAsc(
                        userId);

        for (ClassSchedule item : classes) {

            schedule.add(new ScheduleItemResponse(
                    item.getId(),
                    "CLASS",
                    item.getCourseName(),
                    item.getLocation(),
                    item.getClassDate(),
                    item.getStartTime(),
                    item.getEndTime(),
                    null
            ));
        }

        // Retrieve work shifts

        List<WorkShift> shifts = workShiftRepository
                .findByUserIdOrderByShiftDateAscStartTimeAsc(
                        userId);

        for (WorkShift item : shifts) {

            schedule.add(new ScheduleItemResponse(
                    item.getId(),
                    "WORK",
                    item.getWorkplaceName(),
                    item.getNotes(),
                    item.getShiftDate(),
                    item.getStartTime(),
                    item.getEndTime(),
                    null
            ));
        }

        // Retrieve assignments and exams

        List<AcademicTask> tasks = taskRepository
                .findByUserIdOrderByDueDateAscStartTimeAsc(
                        userId);

        for (AcademicTask item : tasks) {

            schedule.add(new ScheduleItemResponse(
                    item.getId(),
                    item.getTaskType().name(),
                    item.getTitle(),
                    item.getCourseName() + " - "
                        + (item.getDescription() == null
                            ? "" : item.getDescription()),
                    item.getDueDate(),
                    item.getStartTime(),
                    item.getEndTime(),
                    item.getPriority().name()
            ));
        }

        // Sort all commitments by date and time

        schedule.sort(
                Comparator
                    .comparing(ScheduleItemResponse::getDate)
                    .thenComparing(item ->
                        item.getStartTime() == null
                            ? LocalTime.MAX
                            : item.getStartTime())
        );

        return schedule;
    }
}