package com.example.hospitalqueuesystemv2.repository;

import com.example.hospitalqueuesystemv2.entity.Hospital;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface HospitalRepository extends JpaRepository<Hospital, Long> {
    List<Hospital> findAll();
    boolean existsByName( String name);
    boolean existsByPhone( String phone);
    Optional<Hospital> findById(Long id);


}
