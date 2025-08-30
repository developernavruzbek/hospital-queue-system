package com.example.hospitalqueuesystemv2.controller.impl;

import com.example.hospitalqueuesystemv2.controller.AppointmentController;
import com.example.hospitalqueuesystemv2.dto.AppointmentRequestDTO;
import com.example.hospitalqueuesystemv2.message.ResponseMessage;
import com.example.hospitalqueuesystemv2.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AppointmentControllerImpl implements AppointmentController {
    private final AppointmentService appointmentService;

    @Override
    public ResponseEntity<?> getAllAppointments() {
        ResponseMessage responseMessage = appointmentService.getAllAppointments();
        return ResponseEntity.status(responseMessage.getSuccess()?200:400).body(responseMessage);
    }

    @Override
    public ResponseEntity<?> appointment(AppointmentRequestDTO appointmentRequestDTO) {
        ResponseMessage responseMessage = appointmentService.appointment(appointmentRequestDTO);
        return ResponseEntity.status(responseMessage.getSuccess()?200:400).body(responseMessage);
    }

    @Override
    public ResponseEntity<?> getAppointments() {
        ResponseMessage responseMessage = appointmentService.getAppointments();
        return ResponseEntity.status(responseMessage.getSuccess()?200:400).body(responseMessage);
    }

    @Override
    public ResponseEntity<?> getAppointmentsPending() {
        ResponseMessage responseMessage = appointmentService.getAppointmentsPending();
        return ResponseEntity.status(responseMessage.getSuccess()?200:400).body(responseMessage);
    }

    @Override
    public ResponseEntity<?> approveAppointment(Long appointmentId) {
        ResponseMessage responseMessage = appointmentService.approveAppointment(appointmentId);
        return ResponseEntity.status(responseMessage.getSuccess()?200:400).body(responseMessage);
    }

    @Override
    public ResponseEntity<?> getAppointmentsApproved() {
        ResponseMessage responseMessage = appointmentService.getAppointmentsApproved();
        return ResponseEntity.status(responseMessage.getSuccess()?200:400).body(responseMessage);
    }
}
