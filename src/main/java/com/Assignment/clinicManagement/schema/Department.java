package com.Assignment.clinicManagement.schema;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Entity
@SuperBuilder
@Table(name = "department")
@NoArgsConstructor
@Data
@EqualsAndHashCode(callSuper = true)
public class Department extends BaseEntity{

    @Column(name = "name",nullable = false,unique = true)
    String name;

}
