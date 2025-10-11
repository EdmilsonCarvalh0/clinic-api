package com.medicalclinicsystem.clinic_api.api.dto.patient;


import com.medicalclinicsystem.clinic_api.domain.model.entities.Patient;

public record PatientListingData (Long id, String name, String email, String cpf, String phoneNumber) {
    public PatientListingData (Patient patient){
        this(patient.getId(),
                patient.getName(),
                patient.getEmail().toString(),
                patient.getCpf().toString(),
                patient.getPhoneNumber().toString());
    }
}
