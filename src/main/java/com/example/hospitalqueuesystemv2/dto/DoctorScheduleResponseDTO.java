package com.example.hospitalqueuesystemv2.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.DayOfWeek;
import java.time.LocalTime;
@Data
public class DoctorScheduleResponseDTO {
    private Long id;

    @Schema(description = "Day of the week (MONDAY, TUESDAY...)", example = "MONDAY")
    private DayOfWeek dayOfWeek;

    private LocalTime startTime;
    private LocalTime endTime;
}
