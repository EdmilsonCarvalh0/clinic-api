package com.medicalclinicsystem.clinic_api.application.service.consultation.state;

import com.medicalclinicsystem.clinic_api.application.service.consultation.ConsultationStateConverter;
import com.medicalclinicsystem.clinic_api.domain.model.entities.Consultation;
import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.enums.ConsultationStatus;
import jakarta.persistence.Convert;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Convert(converter = ConsultationStateConverter.class)
public class ScheduledState implements ConsultationState{

    @Override
    public ConsultationStatus getStateId() {
        return ConsultationStatus.SCHEDULED;
    }

    @Override
    public String schedule(Consultation consultation) {
        return "Esta consulta já está agendada.";
    }

    @Override
    public String complete(Consultation consultation) {
        consultation.changeState(new CompletedState());
        return "A consulta foi realizada e finalizada.";
    }

    @Override
    public String cancel(Consultation consultation) {
        consultation.changeState(new CanceledState());
        return "A consulta foi cancelada.";
    }

    @Override
    public String reschedule(Consultation consultation) {
        consultation.changeState(new RescheduledState());
        return "A consulta foi reagendada para: " + consultation.getAppointmentDateTime().toString();
    }


}
