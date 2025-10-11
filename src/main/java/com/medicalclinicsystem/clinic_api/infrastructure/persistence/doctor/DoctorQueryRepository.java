package com.medicalclinicsystem.clinic_api.infrastructure.persistence.doctor;

import com.medicalclinicsystem.clinic_api.domain.model.entities.Doctor;

import java.util.Optional;


public interface DoctorQueryRepository {
    Optional<Doctor> findActiveById(Integer id);
}
