package com.example.hospitalqueuesystemv2.dto;

import com.example.hospitalqueuesystemv2.entity.enums.ApplicationStatus;
import com.example.hospitalqueuesystemv2.entity.enums.AppointmentStatus;
import com.example.hospitalqueuesystemv2.entity.enums.Specialization;
import lombok.Data;

@Data
public class DoctorApplicationResponseDTO {
    private Long id;
    private String username;
    private Specialization specialization;
    private String hospitalName;
    private String description;
    private ApplicationStatus applicationStatus;

}
