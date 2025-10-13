package com.medicalclinicsystem.clinic_api.infrastructure.persistence.consultation;

import com.medicalclinicsystem.clinic_api.application.service.consultation.state.ConsultationState;
import com.medicalclinicsystem.clinic_api.domain.model.entities.Consultation;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ConsultationRepository extends JpaRepository<Consultation, Long> {
    Page<Consultation> findByDoctorId(Long id, Pageable pageable);
    Page<Consultation> findByPatientId(Long id, Pageable pageable);

    List<Consultation> findByDoctorId(Long id);
    List<Consultation> findByPatientId(Long id);

    Page<Consultation> findAllByState(ConsultationState state, Pageable pageable);
}
