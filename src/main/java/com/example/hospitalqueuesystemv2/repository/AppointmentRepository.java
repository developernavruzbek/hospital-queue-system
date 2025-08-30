package com.example.hospitalqueuesystemv2.repository;

import com.example.hospitalqueuesystemv2.entity.Appointment;
import com.example.hospitalqueuesystemv2.entity.enums.AppointmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    List<Appointment> findAllByDateAndDoctorIdAndStatus(LocalDate date, Long doctorId, AppointmentStatus status);
    List<Appointment> findAllByUserId(Long userId);
    List<Appointment> findAllByDoctorIdAndStatus(Long doctorId, AppointmentStatus status);


}
