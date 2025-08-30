package com.example.hospitalqueuesystemv2.repository;

import com.example.hospitalqueuesystemv2.entity.DoctorApplication;
import com.example.hospitalqueuesystemv2.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DoctorApplicationRepository extends JpaRepository<DoctorApplication, Long> {

    Optional<DoctorApplication> findByUserId(Long userId);
}
