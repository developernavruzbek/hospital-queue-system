package com.example.hospitalqueuesystemv2.repository;

import com.example.hospitalqueuesystemv2.entity.ScheduleException;
import com.example.hospitalqueuesystemv2.entity.enums.ExceptionType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ScheduleExceptionRepository extends JpaRepository<ScheduleException, Long> {
    boolean existsByDoctorIdAndDateAndType(Long doctorId, LocalDate date, ExceptionType type);

    Optional<ScheduleException> findByDoctorIdAndDate(Long doctorId, LocalDate date);

    List<ScheduleException> findAllByDoctorId(Long doctorId);

    List<ScheduleException> findAllByDoctorIdAndDateIsAfter(Long doctorId, LocalDate date);


}
