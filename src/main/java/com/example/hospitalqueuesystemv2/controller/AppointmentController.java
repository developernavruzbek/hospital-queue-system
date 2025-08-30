package com.example.hospitalqueuesystemv2.controller;

import com.example.hospitalqueuesystemv2.dto.AppointmentRequestDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/appointment")
public interface AppointmentController {

    @GetMapping()
    ResponseEntity<?> getAllAppointments();

    @PostMapping()
    ResponseEntity<?> appointment(@RequestBody AppointmentRequestDTO appointmentRequestDTO);

    @GetMapping("/my-appointments")
    ResponseEntity<?> getAppointments();

    @GetMapping("/appointments-pending")
    ResponseEntity<?> getAppointmentsPending();

    @PostMapping("/confirmation/{id}")
    ResponseEntity<?> approveAppointment(@PathVariable("id") Long appointmentId);

    @GetMapping("/appointments-approved")
    ResponseEntity<?> getAppointmentsApproved();







}
