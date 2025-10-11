package com.medicalclinicsystem.clinic_api.application.service.consultation.state;

import com.medicalclinicsystem.clinic_api.application.service.consultation.ConsultationStateConverter;
import com.medicalclinicsystem.clinic_api.domain.model.entities.Consultation;
import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.enums.ConsultationStatus;
import jakarta.persistence.Convert;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Convert(converter = ConsultationStateConverter.class)
public class PendingReschedulingState implements ConsultationState {

    @Override
    public ConsultationStatus getStateId() {
        return ConsultationStatus.PENDING_RESCHEDULING;
    }

    @Override
    public String schedule(Consultation consultation) {
        return "";
    }

    @Override
    public String complete(Consultation consultation) {
        return "";
    }

    @Override
    public String cancel(Consultation consultation) {
        return "";
    }

    @Override
    public String reschedule(Consultation consultation) {
        return "";
    }
}