package com.Assignment.clinicManagement.schema;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;

@Entity
@SuperBuilder
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@Table(name = "doctor")
public class Doctor extends User{

    @Column(name = "license_number",nullable = false,unique = true)
    private String licenseNumber;

    @Column(name = "consultation_fee",nullable = false)
    private BigDecimal consultationFee;

    @Column(name = "doctor_status",nullable = false)
    @Enumerated(value = jakarta.persistence.EnumType.STRING)
    private DoctorStatus doctorStatus;

}
