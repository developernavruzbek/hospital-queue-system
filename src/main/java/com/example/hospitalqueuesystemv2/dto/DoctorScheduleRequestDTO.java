package com.example.hospitalqueuesystemv2.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.DayOfWeek;
import java.time.LocalTime;

@Data
public class DoctorScheduleRequestDTO {

    @Schema(description = "Day of the week", example = "MONDAY")
    @NotNull(message = "The day of the week cannot be free")
    private DayOfWeek dayOfWeek;

    @Schema(type = "string", example = "09:00:00", description = "Start time (HH:mm:ss)")
    @JsonFormat(pattern = "HH:mm:ss")
    @NotNull(message = "The start time cannot be empty")
    private LocalTime startTime;

    @Schema(type = "string", example = "17:00:00", description = "End time (HH:mm:ss)")
    @JsonFormat(pattern = "HH:mm:ss")
    @NotNull(message = "The end time cannot be empty")
    private LocalTime endTime;
}
