package com.Assignment.clinicManagement.schema;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.*;

@MappedSuperclass
@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
public class User extends BaseEntity{

    @Column(name = "name",nullable = false)
    private String name;

    @Column(name = "phone_number",nullable = false)
    private String phoneNumber;
}
