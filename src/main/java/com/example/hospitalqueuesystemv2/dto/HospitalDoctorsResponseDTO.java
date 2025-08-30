package com.example.hospitalqueuesystemv2.dto;

import com.example.hospitalqueuesystemv2.entity.enums.Specialization;
import com.example.hospitalqueuesystemv2.entity.enums.VisitType;
import lombok.Data;

import java.util.List;

@Data
public class HospitalDoctorsResponseDTO {
    private Long id;
    private String doctorFullName;
    private Specialization specialization;
    private List<VisitType> allowedVisitTypes;

}
