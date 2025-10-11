package com.medicalclinicsystem.clinic_api.infrastructure.persistence.doctor;

import com.medicalclinicsystem.clinic_api.domain.model.entities.Doctor;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
@AllArgsConstructor
public class DoctorQueryRepositoryImpl implements DoctorQueryRepository {

    private final DoctorRepository repository;

    @Override
    public Optional<Doctor> findActiveById(Integer id) {
        return repository.findByIdAndActiveTrue(id);
    }
}
