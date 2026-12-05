package com.studyshift.balance.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.studyshift.balance.model.ClassSchedule;

@Repository
public interface ClassScheduleRepository
        extends JpaRepository<ClassSchedule, Long> {

    List<ClassSchedule> findByUserIdOrderByClassDateAscStartTimeAsc(
            Long userId);

    Optional<ClassSchedule> findByIdAndUserId(
            Long id, Long userId);
}