package com.example.hospitalqueuesystemv2.controller;

import com.example.hospitalqueuesystemv2.dto.DoctorApplicationAddDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/doctor-application")
public interface DoctorApplicationController {

    @GetMapping()
    ResponseEntity<?> getApplications();

    @PostMapping("/create")
    ResponseEntity<?> applyDoctor(@RequestBody DoctorApplicationAddDTO doctorApplicationAddDTO);

    @GetMapping("/my-applications")
    ResponseEntity<?> getMyDoctorApply();

    @PostMapping("/approve/{id}")
    ResponseEntity<?> approvedApplication(@PathVariable("id") Long applicationId);


    @PostMapping("/rejected/{id}")
    ResponseEntity<?> rejectedApplication(@PathVariable("id") Long applicationId);
}
