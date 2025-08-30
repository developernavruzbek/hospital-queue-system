package com.example.hospitalqueuesystemv2.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;

@Data
public class OffDayRequestDTO {
    @Schema(description = "Dam olish kuni sana", example = "2025-09-01")
    private LocalDate date;
}

