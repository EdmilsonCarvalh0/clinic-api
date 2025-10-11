package com.medicalclinicsystem.clinic_api.api.dto.doctor;

import com.medicalclinicsystem.clinic_api.domain.model.entities.Doctor;
import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.DataAddress;

public record DoctorDatailData(
        Long id,
        String name,
        String email,
        String phoneNumber,
        String crm,
        String specialty,
        DataAddress address
) {
    public DoctorDatailData (Doctor doctor){
        this(doctor.getId(),
                doctor.getName(),
                doctor.getEmail().toString(),
                doctor.getPhoneNumber().toString(),
                doctor.getCrm().toString(),
                doctor.getSpecialty().toString(),
                new DataAddress(doctor.getAddress()));
    }
}