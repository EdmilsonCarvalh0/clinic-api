package com.medicalclinicsystem.clinic_api.application.service.consultation;

import com.medicalclinicsystem.clinic_api.application.consultation.state.*;
import com.medicalclinicsystem.clinic_api.application.service.consultation.state.ConsultationState;
import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.enums.ConsultationStatus;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class ConsultationStateConverter implements AttributeConverter<ConsultationState, String> {

    @Override
    public String convertToDatabaseColumn(ConsultationState attribute) {
        return attribute.getStateId().name();
    }

    @Override
    public ConsultationState convertToEntityAttribute(String id){
        ConsultationStatus status = ConsultationStatus.valueOf(id);
        var state = ConsultationState.getState(status);
        return state;
    }
}
