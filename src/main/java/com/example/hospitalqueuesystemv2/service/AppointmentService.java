package com.example.hospitalqueuesystemv2.service;

import com.example.hospitalqueuesystemv2.dto.AppointmentRequestDTO;
import com.example.hospitalqueuesystemv2.message.ResponseMessage;
import org.springframework.stereotype.Service;

@Service
public interface AppointmentService {

    ResponseMessage getAllAppointments();

    ResponseMessage appointment(AppointmentRequestDTO appointmentRequestDTO);

    ResponseMessage getAppointments();

    ResponseMessage getAppointmentsPending();

    ResponseMessage approveAppointment(Long appointmentId);

    ResponseMessage getAppointmentsApproved();


}
