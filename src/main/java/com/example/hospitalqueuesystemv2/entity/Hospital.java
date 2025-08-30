package com.example.hospitalqueuesystemv2.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "hospitals")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Hospital extends AbsEntity {
    private String name;
    private String address;
    private String phone;

    // Keyinchalik location qidirish uchun
    private Double latitude;
    private Double longitude;
}
