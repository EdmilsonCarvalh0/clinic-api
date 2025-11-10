package com.medicalclinicsystem.clinic_api.api.dto.patient;

import com.medicalclinicsystem.clinic_api.domain.model.entities.Patient;
import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.dto.AddressData;
import com.medicalclinicsystem.clinic_api.shared.datetime.DateTimeUtils;

import java.time.format.DateTimeFormatter;

public record PatientDatailData(
        Long id,
        String name,
        String email,
        String phoneNumber,
        String cpf,
        String dateOfBirth,
        AddressData address
) {
    public PatientDatailData(Patient patient){
        this(patient.getId(),
                patient.getName(),
                patient.getEmail().toString(),
                patient.getPhoneNumber().toString(),
                patient.getCpf().toString(),
                DateTimeUtils.formatDate(patient.getDateOfBirth()),
                new AddressData(patient.getAddress()));
    }
}
