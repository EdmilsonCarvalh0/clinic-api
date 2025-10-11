package com.medicalclinicsystem.clinic_api.infrastructure.persistence.consultation;

import com.medicalclinicsystem.clinic_api.application.service.consultation.state.ConsultationState;
import com.medicalclinicsystem.clinic_api.domain.model.entities.Consultation;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConsultationRepository extends JpaRepository<Consultation, Long> {
    Page<Consultation> findByPatientId(Long patientId, Pageable pageable);
    Page<Consultation> findByDoctorId(Long patientId, Pageable pageable);

    Page<Consultation> findAllByState(ConsultationState state, Pageable pageable);
}
