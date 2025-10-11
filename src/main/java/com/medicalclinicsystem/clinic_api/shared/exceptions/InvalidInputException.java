package com.medicalclinicsystem.clinic_api.shared.exceptions;

public class InvalidInputException extends RuntimeException {
    public InvalidInputException(String attributeName, String message) {
        super("Campo inválido [" + attributeName + "]:" + message);
    }
}
