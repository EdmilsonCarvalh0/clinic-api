package com.medicalclinicsystem.clinic_api.domain.model.valueobjects.enums;

import com.medicalclinicsystem.clinic_api.shared.constants.ErrorMessages;
import com.medicalclinicsystem.clinic_api.shared.exceptions.InvalidInputException;

public enum Specialty {
    CARDIOLOGIA("Cardiologia"),
    DERMATOLOGIA("Dermatologia"),
    GINECOLOGIA("Ginecologia"),
    ORTOPEDIA("Ortopedia");

    private String specialty;

    Specialty(String specialty){
        this.specialty = specialty;
    }

    public static Specialty fromString(String specialty){
        try {
            return Specialty.valueOf(specialty.trim().toUpperCase());
        } catch (IllegalArgumentException e){
            throw new InvalidInputException("ESPECIALIDADE", ErrorMessages.INVALID_SPECIALTY);
        }
    }
}
