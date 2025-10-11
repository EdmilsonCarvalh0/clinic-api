package com.medicalclinicsystem.clinic_api.infrastructure.persistence.doctor;

import com.medicalclinicsystem.clinic_api.domain.model.entities.Doctor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DoctorRepository extends JpaRepository<Doctor, Integer> {
    Page<Doctor> findAllByActiveTrue(Pageable pageable);

    Optional<Doctor> findDoctorById(Integer id);

    Optional<Doctor> findByIdAndActiveTrue(Integer id);
}
