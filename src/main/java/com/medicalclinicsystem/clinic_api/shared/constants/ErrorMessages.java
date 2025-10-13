package com.medicalclinicsystem.clinic_api.shared.constants;

public final class ErrorMessages {
    private ErrorMessages() {}

    public static final String DOCTOR_NOT_FOUND = "Médico não encontrado ou inativo";
    public static final String PATIENT_NOT_FOUND = "Paciente não encontrado ou inativo";
    public static final String CONSULTATION_NOT_FOUND = "Consulta não encontrada.";

    public static final String INVALID_CPF = "CPF inválido.";
    public static final String INVALID_CRM_NUMBER = "Número de CRM inválido.";
    public static final String INVALID_REGISTRATION_STATE = "Não corresponde a um estado brasileiro.";
    public static final String INVALID_EMAIL = "Email inválido.";
    public static final String INVALID_CONSULTATION_STATUS = "Status da consulta inválido.";
    public static final String INVALID_SPECIALTY = "Especialidade não registrada ou inválida.";

    public static final String APPOINTMENT_CONFLICT = "Já existe uma consulta nesse horário.";
    public static final String REATROACTIVE_APPOINTMENT = "O agendamento solicitado é retroativo.";
}