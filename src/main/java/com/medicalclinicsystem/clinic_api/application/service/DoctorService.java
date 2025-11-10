package com.medicalclinicsystem.clinic_api.application.service;

import com.medicalclinicsystem.clinic_api.api.dto.doctor.DoctorDatailData;
import com.medicalclinicsystem.clinic_api.api.dto.doctor.DoctorRegisterData;
import com.medicalclinicsystem.clinic_api.api.dto.doctor.DoctorUpdateData;
import com.medicalclinicsystem.clinic_api.domain.model.entities.Doctor;
import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.Address;
import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.PhoneNumber;
import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.builders.CrmBuilder;
import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.builders.EmailBuilder;
import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.enums.Specialty;
import com.medicalclinicsystem.clinic_api.infrastructure.persistence.doctor.DoctorRepository;
import com.medicalclinicsystem.clinic_api.application.validator.ValidatorFactory;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class DoctorService {
    private final DoctorRepository repository;
    private final ValidatorFactory factory;

    @Autowired
    public DoctorService(DoctorRepository repository, ValidatorFactory factory){
        this.repository = repository;
        this.factory = factory;
    }

    @Transactional
    public DoctorDatailData register(DoctorRegisterData dto) {
        Doctor doctor = Doctor.builder()
                .name(dto.name())
                .email(EmailBuilder.build(dto.email(), factory))
                .crm(CrmBuilder.build(dto.crm(), factory))
                .phoneNumber(new PhoneNumber(dto.phoneNumber()))
                .specialty(Specialty.fromString(dto.specialty()))
                .address(new Address(dto.address()))
                .active(true)
                .build();
        repository.save(doctor);

        return new DoctorDatailData(doctor);
    }

    public Page<DoctorDatailData> getAllDoctors(Pageable pageable) {
        return repository.findAllByActiveTrue(pageable)
                .map(DoctorDatailData::new);
    }

    public Optional<DoctorDatailData> getDoctorById(Integer id){
        return repository.findById(id)
                .map(DoctorDatailData::new);
    }

    public void updateDoctorById(DoctorUpdateData dto) {
        var doctor = repository.findDoctorById(dto.id())
                .orElseThrow(() -> new EntityNotFoundException("Médico não encontrado."));

        Doctor doctorBuilder = Doctor.builder()
                .id(doctor.getId())
                .name(doctor.getName())
                .specialty(doctor.getSpecialty())
                .crm(doctor.getCrm())
                .email(dto.email() != null ?
                        EmailBuilder.build(dto.email(), factory) : doctor.getEmail())
                .phoneNumber(dto.phoneNumber() != null ?
                        new PhoneNumber(dto.phoneNumber()) : doctor.getPhoneNumber())
                .address(dto.address() != null ?
                        doctor.getAddress().updateInfo(dto.address()) : doctor.getAddress())
                .active(doctor.getActive())
                .build();

        repository.saveAndFlush(doctorBuilder);
    }

    @Transactional
    public void deleteDoctorById(Integer id) {
        var doctor = repository.getReferenceById(id);
        doctor.setActive(false);
    }
}