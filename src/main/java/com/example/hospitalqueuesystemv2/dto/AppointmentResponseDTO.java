package com.example.hospitalqueuesystemv2.dto;

import com.example.hospitalqueuesystemv2.entity.enums.AppointmentStatus;
import com.example.hospitalqueuesystemv2.entity.enums.VisitType;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class AppointmentResponseDTO {
    private Long id;
    private String username;
    private String doctorName;
    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;
    private VisitType visitType;
    private AppointmentStatus  status;

}
