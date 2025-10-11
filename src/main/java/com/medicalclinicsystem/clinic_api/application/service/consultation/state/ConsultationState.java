package com.medicalclinicsystem.clinic_api.application.service.consultation.state;

import com.medicalclinicsystem.clinic_api.domain.model.entities.Consultation;
import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.enums.ConsultationStatus;


public interface ConsultationState {

    String schedule(Consultation consultation);
    String complete(Consultation consultation);
    String cancel(Consultation consultation);
    String reschedule(Consultation consultation);

    ConsultationStatus getStateId();

    static ConsultationState getState(ConsultationStatus id){
        return switch (id) {
            case SCHEDULED -> new ScheduledState();
            case COMPLETED -> new CompletedState();
            case CANCELED -> new CanceledState();
            case RESCHEDULED -> new RescheduledState();
            case PENDING_RESCHEDULING -> new PendingReschedulingState();
        };
    }
}
