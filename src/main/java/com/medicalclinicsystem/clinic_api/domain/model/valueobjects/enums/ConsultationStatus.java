package com.medicalclinicsystem.clinic_api.domain.model.valueobjects.enums;

import com.medicalclinicsystem.clinic_api.shared.constants.ErrorMessages;
import com.medicalclinicsystem.clinic_api.shared.exceptions.InvalidInputException;

public enum ConsultationStatus {
    SCHEDULED("Scheduled"),
    COMPLETED("Completed"),
    CANCELED("Canceled"),
    RESCHEDULED("Rescheduled"),
    PENDING_RESCHEDULING("Pending-Rescheduling");

    private String status;

    ConsultationStatus(String value){
        this.status = value;
    }

    public static ConsultationStatus constains(String value){
        try {
            return ConsultationStatus.valueOf(value.trim().toUpperCase());
        } catch (IllegalArgumentException ex) {
            throw new InvalidInputException("ESTADO DA CONSULTA", ErrorMessages.INVALID_CONSULTATION_STATUS);
        }
    }
}
