package com.example.hospitalqueuesystemv2.entity;

import com.example.hospitalqueuesystemv2.entity.enums.ExceptionType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToOne;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Data
public class ScheduleException extends AbsEntity {

    @ManyToOne
    private User doctor;

    private LocalDate date;

    @Enumerated(EnumType.STRING)
    private ExceptionType type;

    // Faqat CUSTOM_HOURS uchun ishlatiladi
    private LocalTime startTime;
    private LocalTime endTime;
}


