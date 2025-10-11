package com.medicalclinicsystem.clinic_api.application.service.consultation.state;

import com.medicalclinicsystem.clinic_api.application.service.consultation.ConsultationStateConverter;
import com.medicalclinicsystem.clinic_api.domain.model.entities.Consultation;
import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.enums.ConsultationStatus;
import jakarta.persistence.Convert;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Convert(converter = ConsultationStateConverter.class)
public class CompletedState implements ConsultationState {

    @Override
    public ConsultationStatus getStateId(){
        return ConsultationStatus.COMPLETED;
    }

    @Override
    public String schedule(Consultation consultation) {
        return "A consulta já foi realizada em: " + consultation.getAppointmentDateTime().toString();
    }

    @Override
    public String complete(Consultation consultation) {
        return "A consulta já foi realizada em: " + consultation.getAppointmentDateTime().toString();
    }

    @Override
    public String cancel(Consultation consultation) {
        return "Não há como cancelar uma consulta já realizada.";
    }

    @Override
    public String reschedule(Consultation consultation) {
        return "Não há como reagendar uma consulta já realizada.";
    }
}
