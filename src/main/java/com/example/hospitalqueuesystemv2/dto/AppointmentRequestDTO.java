package com.example.hospitalqueuesystemv2.dto;

import com.example.hospitalqueuesystemv2.entity.enums.VisitType;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class AppointmentRequestDTO {
    private Long doctorId;

    @Schema(type = "string", example = "2025-08-24", description = "Sanasi (yyyy-MM-dd)")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate date;

    @Schema(type = "string", example = "09:00:00", description = "Boshlanish vaqti (HH:mm:ss)")
    @JsonFormat(pattern = "HH:mm:ss")
    private LocalTime startTime;

    @Schema(description = "Tanlayotgan doctoringiz visitType lari .Misol: 'CONSULTATION', 'CHECKUP', 'SURGERY'")
    private VisitType visitType;
}
