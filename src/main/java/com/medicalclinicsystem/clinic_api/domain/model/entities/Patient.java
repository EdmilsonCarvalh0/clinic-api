package com.medicalclinicsystem.clinic_api.domain.model.entities;

import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.Address;
import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.Cpf;
import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.Email;
import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.PhoneNumber;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "patients")
@Entity
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    @Embedded
    private Email email;

    @Embedded
    private PhoneNumber phoneNumber;

    @Embedded
    private Cpf cpf;

    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;

    @Embedded
    private Address address;

    @Setter
    private Boolean active;
}