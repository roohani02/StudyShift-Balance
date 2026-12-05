package com.studyshift.balance.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.studyshift.balance.model.WorkShift;

@Repository
public interface WorkShiftRepository
        extends JpaRepository<WorkShift, Long> {

    List<WorkShift> findByUserIdOrderByShiftDateAscStartTimeAsc(
            Long userId);

    Optional<WorkShift> findByIdAndUserId(
            Long id, Long userId);
}