package com.medicalclinicsystem.clinic_api.application.service.consultation.state;

import com.medicalclinicsystem.clinic_api.application.service.consultation.ConsultationStateConverter;
import com.medicalclinicsystem.clinic_api.domain.model.entities.Consultation;
import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.enums.ConsultationStatus;
import jakarta.persistence.Convert;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Convert(converter = ConsultationStateConverter.class)
public class CanceledState implements ConsultationState{

    @Override
    public ConsultationStatus getStateId(){
        return ConsultationStatus.CANCELED;
    }

    @Override
    public String schedule(Consultation consultation) {
        return "A consulta foi cancelada, ela pode ser reagendada.";
    }

    @Override
    public String complete(Consultation consultation) {
        return "Não há como finalizar uma consulta cancelada.";
    }

    @Override
    public String cancel(Consultation consultation) {
        return "A consulta já foi cancelada anteriormente.";
    }

    @Override
    public String reschedule(Consultation consultation) {
//        consultation.changeState(new ReschedulingState());
        return "A consulta foi reagendada.";
    }
}
