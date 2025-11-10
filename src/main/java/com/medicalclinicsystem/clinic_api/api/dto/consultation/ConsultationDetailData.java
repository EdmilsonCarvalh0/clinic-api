package com.medicalclinicsystem.clinic_api.api.dto.consultation;

import com.medicalclinicsystem.clinic_api.api.dto.doctor.DoctorListingData;
import com.medicalclinicsystem.clinic_api.api.dto.patient.PatientListingData;
import com.medicalclinicsystem.clinic_api.domain.model.entities.Consultation;
import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.enums.ConsultationStatus;
import com.medicalclinicsystem.clinic_api.shared.datetime.DateTimePatterns;
import com.medicalclinicsystem.clinic_api.shared.datetime.DateTimeUtils;


public record ConsultationDetailData(
        Long id,
        PatientListingData patient,
        DoctorListingData doctor,
        String date,
        String hour,
        ConsultationStatus state
) {
    public ConsultationDetailData(Consultation c){
        this(
                c.getId(),
                new PatientListingData(c.getPatient()),
                new DoctorListingData(c.getDoctor()),
                DateTimeUtils.formatDate(c.getAppointmentDateTime().getLocalDateTime()),
                DateTimeUtils.formatTime(c.getAppointmentDateTime().getLocalDateTime()),
                c.getState().getStateId());
    }
}
