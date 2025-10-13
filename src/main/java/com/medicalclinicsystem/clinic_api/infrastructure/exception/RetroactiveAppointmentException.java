package com.medicalclinicsystem.clinic_api.infrastructure.exception;

public class RetroactiveAppointmentException extends RuntimeException {
    public RetroactiveAppointmentException(String message) {
        super(message);
    }
}
