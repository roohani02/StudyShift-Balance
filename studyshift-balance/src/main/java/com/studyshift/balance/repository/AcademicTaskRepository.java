package com.studyshift.balance.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.studyshift.balance.model.AcademicTask;
import com.studyshift.balance.model.AcademicTask.Priority;

@Repository
public interface AcademicTaskRepository
        extends JpaRepository<AcademicTask, Long> {

    List<AcademicTask> findByUserIdOrderByDueDateAscStartTimeAsc(
            Long userId);

    Optional<AcademicTask> findByIdAndUserId(
            Long id, Long userId);

    List<AcademicTask> findByUserIdAndPriorityOrderByDueDateAsc(
            Long userId, Priority priority);
}