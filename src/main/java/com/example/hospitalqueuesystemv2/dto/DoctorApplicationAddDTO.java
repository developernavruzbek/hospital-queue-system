package com.example.hospitalqueuesystemv2.dto;

import com.example.hospitalqueuesystemv2.entity.enums.Specialization;
import lombok.Data;

@Data
public class DoctorApplicationAddDTO {
    private Specialization specialization;
    private Long hospitalId;
    private String description;

}
