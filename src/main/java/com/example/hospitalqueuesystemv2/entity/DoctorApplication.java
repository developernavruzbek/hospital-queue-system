package com.example.hospitalqueuesystemv2.entity;

import com.example.hospitalqueuesystemv2.entity.enums.ApplicationStatus;
import com.example.hospitalqueuesystemv2.entity.enums.Specialization;
import com.example.hospitalqueuesystemv2.entity.enums.VisitType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "doctor_applications")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DoctorApplication extends AbsEntity {
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Enumerated(EnumType.STRING)
    private Specialization specialization;

    @ManyToOne
    @JoinColumn(name = "hospital_id", nullable = false)
    private Hospital hospital;

    private String description;
    @Enumerated(EnumType.STRING)
    private ApplicationStatus status = ApplicationStatus.PENDING;
}
