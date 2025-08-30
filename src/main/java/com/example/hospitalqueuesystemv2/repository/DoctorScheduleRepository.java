package com.example.hospitalqueuesystemv2.repository;

import com.example.hospitalqueuesystemv2.entity.DoctorSchedule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DoctorScheduleRepository extends JpaRepository<DoctorSchedule, Long> {

    List<DoctorSchedule> findAllByDoctorId(Long doctorId);

}
