package com.medicalclinicsystem.clinic_api.api.dto.patient;

import com.medicalclinicsystem.clinic_api.domain.model.entities.Patient;
import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.DataAddress;

import java.time.format.DateTimeFormatter;

public record PatientDatailData(
        Long id,
        String name,
        String email,
        String phoneNumber,
        String cpf,
        String dateOfBirth,
        DataAddress address
) {
    public PatientDatailData(Patient patient){
        this(patient.getId(),
                patient.getName(),
                patient.getEmail().toString(),
                patient.getPhoneNumber().toString(),
                patient.getCpf().toString(),
                patient.getDateOfBirth().format(DateTimeFormatter.ofPattern("dd/MM/yyyy hh:mm")),
                new DataAddress(patient.getAddress()));
    }
}
