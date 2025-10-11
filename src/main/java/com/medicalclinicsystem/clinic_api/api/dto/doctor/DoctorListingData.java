package com.medicalclinicsystem.clinic_api.api.dto.doctor;

import com.medicalclinicsystem.clinic_api.domain.model.entities.Doctor;
import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.enums.Specialty;

public record DoctorListingData(Long id, String name, String email, String crm, Specialty specialty) {

    public DoctorListingData (Doctor doctor){
        this(doctor.getId(),
                doctor.getName(),
                doctor.getEmail().toString(),
                doctor.getCrm().toString(),
                doctor.getSpecialty()
        );
    }
}
