package com.example.hospitalqueuesystemv2.service.impl;

import com.example.hospitalqueuesystemv2.dto.AppointmentResponseDTO;
import com.example.hospitalqueuesystemv2.dto.DoctorApplicationResponseDTO;
import com.example.hospitalqueuesystemv2.entity.Appointment;
import com.example.hospitalqueuesystemv2.entity.DoctorApplication;
import org.springframework.stereotype.Service;

@Service
public class CommonService {

    public AppointmentResponseDTO mapToAppointmentResponseDTO(Appointment appointment) {
        AppointmentResponseDTO appointmentResponseDTO = new AppointmentResponseDTO();

        appointmentResponseDTO.setId(appointment.getId());
        appointmentResponseDTO.setUsername(appointment.getUser().getFullName());
        appointmentResponseDTO.setDoctorName(appointment.getDoctor().getFullName());
        appointmentResponseDTO.setDate(appointment.getDate());
        appointmentResponseDTO.setStartTime(appointment.getStartTime());
        appointmentResponseDTO.setEndTime(appointment.getEndTime());
        appointmentResponseDTO.setVisitType(appointment.getVisitType());
        appointmentResponseDTO.setStatus(appointment.getStatus());
        return appointmentResponseDTO;
    }



    private DoctorApplicationResponseDTO getDoctorApplicationResponse(DoctorApplication doctorApplication) {

        DoctorApplicationResponseDTO doctorApplicationResponseDTO = new DoctorApplicationResponseDTO();
        doctorApplicationResponseDTO.setId(doctorApplication.getId());
        doctorApplicationResponseDTO.setDescription(doctorApplication.getDescription());
        doctorApplicationResponseDTO.setSpecialization( doctorApplication.getSpecialization());
        doctorApplicationResponseDTO.setUsername(doctorApplication.getUser().getFullName());
        doctorApplicationResponseDTO.setHospitalName(doctorApplication.getHospital().getName());
        doctorApplicationResponseDTO.setApplicationStatus(doctorApplication.getStatus());
        return doctorApplicationResponseDTO;
    }


}
