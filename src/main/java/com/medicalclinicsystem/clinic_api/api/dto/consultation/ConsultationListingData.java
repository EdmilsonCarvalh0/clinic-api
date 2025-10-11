package com.medicalclinicsystem.clinic_api.api.dto.consultation;

import com.medicalclinicsystem.clinic_api.api.dto.doctor.DoctorListingData;
import com.medicalclinicsystem.clinic_api.api.dto.patient.PatientListingData;
import com.medicalclinicsystem.clinic_api.domain.model.entities.Consultation;
import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.enums.ConsultationStatus;

import java.time.LocalDateTime;

public record ConsultationListingData(
        Long id,
        PatientListingData patient,
        DoctorListingData doctor,
        LocalDateTime dateTime,
        ConsultationStatus state
) {
    public ConsultationListingData (Consultation c){
        this(
                c.getId(),
                new PatientListingData(c.getPatient()),
                new DoctorListingData(c.getDoctor()),
                c.getAppointmentDateTime().getLocalDateTime(),
                c.getState().getStateId());
    }
}