package com.medicalclinicsystem.clinic_api.domain.model.entities;

import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.Address;
import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.Crm;
import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.Email;
import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.PhoneNumber;
import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.enums.Specialty;
import jakarta.persistence.*;
import lombok.*;


@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "doctors")
@Entity(name = "doctor")
@EqualsAndHashCode(of = "id")
public class Doctor{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    @Embedded
    private Email email;

    @Embedded
    private PhoneNumber phoneNumber;

    @Embedded
    private Crm crm;

    @Enumerated(EnumType.STRING)
    private Specialty specialty;

    @Embedded
    private Address address;

    @Setter
    private Boolean active;
}