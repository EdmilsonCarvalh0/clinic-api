package com.medicalclinicsystem.clinic_api.infrastructure.persistence.patient;

import com.medicalclinicsystem.clinic_api.domain.model.entities.Patient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PatientRepository extends JpaRepository<Patient, Integer> {
    Page<Patient> findAllByActiveTrue(Pageable pageable);

    Optional<Patient> findPatientById(Integer id);

    Optional<Patient> findByIdAndActiveTrue(Integer id);
}
