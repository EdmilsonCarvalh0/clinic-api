package com.medicalclinicsystem.clinic_api.api.dto.consultation;

import com.medicalclinicsystem.clinic_api.api.dto.doctor.DoctorListingData;
import com.medicalclinicsystem.clinic_api.api.dto.patient.PatientListingData;
import com.medicalclinicsystem.clinic_api.domain.model.entities.Consultation;
import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.enums.ConsultationStatus;
import com.medicalclinicsystem.clinic_api.shared.datetime.DateTimePatterns;


public record ConsultationDatailData(
        Long id,
        PatientListingData patient,
        DoctorListingData doctor,
        String date,
        String hour,
        ConsultationStatus state
) {
    public ConsultationDatailData (Consultation c){
        this(
                c.getId(),
                new PatientListingData(c.getPatient()),
                new DoctorListingData(c.getDoctor()),
                c.getAppointmentDateTime().getLocalDateTime().format(DateTimePatterns.DATE_FORMATTER),
                c.getAppointmentDateTime().getLocalDateTime().format(DateTimePatterns.TIME_FORMATTER),
                c.getState().getStateId());
    }
}
