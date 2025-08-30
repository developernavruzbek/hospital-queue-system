package com.example.hospitalqueuesystemv2.controller;

import com.example.hospitalqueuesystemv2.dto.DoctorScheduleRequestDTO;
import com.example.hospitalqueuesystemv2.entity.DoctorSchedule;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/doctor-schedule")
public interface DoctorScheduleController {

    @PostMapping()
    ResponseEntity<?> save(@RequestBody DoctorScheduleRequestDTO doctorScheduleRequestDTO);

    @GetMapping("/{id}")
    ResponseEntity<?> getDoctorSchedule(@PathVariable("id") Long doctorId);



}
