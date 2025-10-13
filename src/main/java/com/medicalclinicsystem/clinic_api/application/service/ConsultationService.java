package com.medicalclinicsystem.clinic_api.application.service;

import com.medicalclinicsystem.clinic_api.application.service.consultation.state.ConsultationState;
import com.medicalclinicsystem.clinic_api.application.service.consultation.state.ScheduledState;
import com.medicalclinicsystem.clinic_api.application.validator.ValidatorFactory;
import com.medicalclinicsystem.clinic_api.api.dto.consultation.ConsultationDatailData;
import com.medicalclinicsystem.clinic_api.api.dto.consultation.ConsultationRegisterData;
import com.medicalclinicsystem.clinic_api.api.dto.consultation.ConsultationListingData;
import com.medicalclinicsystem.clinic_api.domain.model.entities.Doctor;
import com.medicalclinicsystem.clinic_api.domain.model.entities.Patient;
import com.medicalclinicsystem.clinic_api.infrastructure.exception.ConflictException;
import com.medicalclinicsystem.clinic_api.infrastructure.exception.RetroactiveAppointmentException;
import com.medicalclinicsystem.clinic_api.infrastructure.persistence.doctor.DoctorQueryRepository;
import com.medicalclinicsystem.clinic_api.infrastructure.persistence.patient.PatientQueryRepository;
import com.medicalclinicsystem.clinic_api.domain.model.entities.Consultation;
import com.medicalclinicsystem.clinic_api.infrastructure.persistence.consultation.ConsultationRepository;
import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.AppointmentDateTime;
import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.enums.ConsultationStatus;
import com.medicalclinicsystem.clinic_api.shared.constants.ErrorMessages;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.function.Function;

@Service
@AllArgsConstructor
public class ConsultationService {

    private final ValidatorFactory factory;
    private final ConsultationRepository repository;
    private final PatientQueryRepository patientQueryRepository;
    private final DoctorQueryRepository doctorQueryRepository;

    @Transactional
    public ConsultationDatailData saveConsultation(ConsultationRegisterData dto){
        var doctor = doctorQueryRepository.findActiveById(dto.doctorId())
                .orElseThrow(() -> new EntityNotFoundException(ErrorMessages.DOCTOR_NOT_FOUND));
        var patient = patientQueryRepository.findActiveById(dto.patientId())
                .orElseThrow(() -> new EntityNotFoundException(ErrorMessages.PATIENT_NOT_FOUND));

        var appointment = new AppointmentDateTime(dto.date(), dto.hour(), factory);

        checkConflict(appointment, doctor, patient);
        checkIfTheAppointmentIsRetroactive(appointment);

        var consultation = Consultation.builder()
                .patient(patient)
                .doctor(doctor)
                .appointmentDateTime(appointment)
                .state(new ScheduledState())
                .build();

        repository.save(consultation);

        return new ConsultationDatailData(consultation);
    }

    public String confirmConsultation(Long id){
        return repository.findById(id)
                .map(consultation -> {
                    var result = consultation.getState().schedule(consultation);
                    repository.saveAndFlush(consultation);
                    return result;
                })
                .orElseGet(() -> "A consulta informada não existe.");
    }

    public Page<ConsultationListingData> findAll(Pageable pageable) {
        return repository.findAll(pageable)
                .map(ConsultationListingData::new);
    }

    public Page<ConsultationListingData> findAllByState(String state, Pageable pageable){
        var enumState = ConsultationStatus.valueOf(state);
        var consultationState = ConsultationState.getState(enumState);
        return repository.findAllByState(consultationState, pageable)
                .map(ConsultationListingData::new);
    }

    public Page<ConsultationListingData> findByPatient(Long patientId, Pageable pageable){
        return repository.findByPatientId(patientId, pageable)
                .map(ConsultationListingData::new);
    }

    public Page<ConsultationListingData> findByDoctor(Long doctorId, Pageable pageable){
        return repository.findByDoctorId(doctorId, pageable)
                .map(ConsultationListingData::new);
    }

    @Transactional
    public void cancelConsultation(Long id) {
        var consultation = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(ErrorMessages.CONSULTATION_NOT_FOUND));

        var state = consultation.getState();
        state.cancel(consultation);

        repository.save(consultation);
    }

    private void checkConflict(AppointmentDateTime appointment, Doctor doctor, Patient patient) {
        var doctorConsultations = repository.findByDoctorId(doctor.getId());
        var patientConsultations = repository.findByPatientId(patient.getId());

        checkTimeConflict(doctorConsultations, Consultation::getAppointmentDateTime, appointment);
        checkTimeConflict(patientConsultations, Consultation::getAppointmentDateTime, appointment);
    }

    private <T> void checkTimeConflict(List<T> consultations,
                                  Function<T, AppointmentDateTime> extractor,
                                  AppointmentDateTime appointment){

        boolean hasConflict = consultations.stream()
                .anyMatch(c -> extractor.apply(c)
                        .getLocalDateTime()
                        .isEqual(appointment.getLocalDateTime()));

        if (hasConflict){
            throw new ConflictException(ErrorMessages.APPOINTMENT_CONFLICT);
        }
    }

    public void checkIfTheAppointmentIsRetroactive(AppointmentDateTime appointment){
        if (appointment.getLocalDateTime().isBefore(LocalDateTime.now())){
            throw new RetroactiveAppointmentException(ErrorMessages.REATROACTIVE_APPOINTMENT);
        }
    }
}
