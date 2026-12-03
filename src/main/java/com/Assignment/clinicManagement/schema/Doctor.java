package com.Assignment.clinicManagement.schema;

import jakarta.persistence.*;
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

    @JoinColumn(name = "department_id",nullable = false)
    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    private Department departmentId;

}
