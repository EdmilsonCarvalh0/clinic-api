package com.medicalclinicsystem.clinic_api.infrastructure.persistence.patient;

import com.medicalclinicsystem.clinic_api.domain.model.entities.Patient;

import java.util.Optional;

public interface PatientQueryRepository {
    Optional<Patient> findActiveById(Integer id);
}
