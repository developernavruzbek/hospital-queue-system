package com.example.hospitalqueuesystemv2.dto;

import com.example.hospitalqueuesystemv2.entity.enums.ExceptionType;
import lombok.Data;

import java.time.DayOfWeek;
import java.time.LocalDate;

@Data
public class ScheduleExceptionResponseDTO {
    private Long id;
    private String doctorName;
    private LocalDate date;
    private DayOfWeek dayOfWeek;
    private ExceptionType type;


}
