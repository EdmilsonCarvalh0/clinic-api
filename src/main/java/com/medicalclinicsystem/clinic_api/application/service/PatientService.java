package com.medicalclinicsystem.clinic_api.application.service;

import com.medicalclinicsystem.clinic_api.api.dto.patient.PatientDatailData;
import com.medicalclinicsystem.clinic_api.api.dto.patient.PatientListingData;
import com.medicalclinicsystem.clinic_api.api.dto.patient.PatientRegisterData;
import com.medicalclinicsystem.clinic_api.api.dto.patient.PatientUpdateData;
import com.medicalclinicsystem.clinic_api.domain.model.entities.Patient;
import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.Address;
import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.Email;
import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.PhoneNumber;
import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.builders.CpfBuilder;
import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.builders.EmailBuilder;
import com.medicalclinicsystem.clinic_api.infrastructure.persistence.patient.PatientRepository;
import com.medicalclinicsystem.clinic_api.application.validator.ValidatorFactory;
import com.medicalclinicsystem.clinic_api.shared.datetime.DateTimeUtils;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

@Service
public class PatientService {
    private final PatientRepository repository;
    private final ValidatorFactory factory;

    @Autowired
    public PatientService(PatientRepository repository, ValidatorFactory factory){
        this.repository = repository;
        this.factory = factory;
    }

    @Transactional
    public PatientDatailData registerPatient(PatientRegisterData dto){
        Patient patient = Patient.builder()
                .name(dto.name())
                .email(EmailBuilder.build(dto.email(), factory))
                .cpf(new CpfBuilder()
                        .withCpf(dto.cpf())
                        .build(factory))
                .phoneNumber(new PhoneNumber(dto.phoneNumber()))
                .dateOfBirth(DateTimeUtils.parseDate(dto.dateOfBirth()))
                .address(new Address(dto.address()))
                .active(true)
                .build();
        repository.save(patient);

        return new PatientDatailData(patient);
    }

    public Page<PatientListingData> getAllPatients(Pageable pageable){
        return repository.findAllByActiveTrue(pageable)
                .map(PatientListingData::new);
    }

    public Optional<PatientDatailData> getPatient(Integer id){
        return repository.findById(id)
                .map(PatientDatailData::new);
    }

    public void updatePatientById(PatientUpdateData dto){
        var patient = repository.findPatientById(dto.id())
                .orElseThrow(() -> new EntityNotFoundException("Paciente não encontrado."));

        Patient patientBuilder = Patient.builder()
                .id(patient.getId())
                .name(patient.getName())
                .cpf(patient.getCpf())
                .dateOfBirth(patient.getDateOfBirth())
                .email(dto.email() != null ?
                        new Email(dto.email()) : patient.getEmail())
                .phoneNumber(dto.phoneNumber() != null ?
                        new PhoneNumber(dto.phoneNumber()) : patient.getPhoneNumber())
                .address(dto.address() != null ?
                        patient.getAddress().updateInfo(dto.address()) : patient.getAddress())
                .active(patient.getActive())
                .build();

        repository.saveAndFlush(patientBuilder);
    }

    @Transactional
    public void deletePatientById(Integer id){
        var patient = repository.getReferenceById(id);
        patient.setActive(false);
    }
}
