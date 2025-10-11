package com.medicalclinicsystem.clinic_api.infrastructure.persistence.patient;

import com.medicalclinicsystem.clinic_api.domain.model.entities.Patient;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
@AllArgsConstructor
public class PatientQueryRepositoryImpl implements PatientQueryRepository{

    final PatientRepository repository;

    @Override
    public Optional<Patient> findActiveById(Integer id) {
        return repository.findByIdAndActiveTrue(id);
    }
}
