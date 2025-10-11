package com.medicalclinicsystem.clinic_api.api.controller;

import com.medicalclinicsystem.clinic_api.application.service.ConsultationService;
import com.medicalclinicsystem.clinic_api.api.dto.consultation.ConsultationRegisterData;
import com.medicalclinicsystem.clinic_api.api.dto.consultation.ConsultationListingData;
import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.enums.ConsultationStatus;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/consultations")
@AllArgsConstructor
public class ConsultationController {

    private ConsultationService service;

    // POST
    @PostMapping
    public ResponseEntity createConsultation(@Valid @RequestBody ConsultationRegisterData dto,
                                             UriComponentsBuilder uriBuilder){

        var consultationDatailData = service.saveConsultation(dto);
        var uri = uriBuilder.path("/consultations/{id}")
                .buildAndExpand(consultationDatailData.id())
                .toUri();
        return ResponseEntity.created(uri).body(consultationDatailData);
    }

    // GET
    @GetMapping
    public ResponseEntity<Page<ConsultationListingData>> getAllConsultations(
            @PageableDefault(size = 3, sort = {"dateTime"}, direction = Sort.Direction.DESC) Pageable pageable){

        var page = service.findAll(pageable);
        return ResponseEntity.ok(page);
    }

    @GetMapping("/state={state}")
    public ResponseEntity<Page<ConsultationListingData>> getAllByState(
            @PathVariable String state,
            @PageableDefault(size = 3, sort = {"dateTime"}, direction = Sort.Direction.DESC) Pageable pageable){

        ConsultationStatus.constains(state);
        var page = service.findAllByState(state.toUpperCase(), pageable);
        return ResponseEntity.ok(page);
    }

    @GetMapping("/patient={id}")
    public ResponseEntity<Page<ConsultationListingData>> getAllConsultationsByPatientId(
            @PathVariable Long id,
            @PageableDefault(size = 3, sort = {"dateTime"}) Pageable pageable){

        var page = service.findByPatient(id, pageable);
        return ResponseEntity.ok(page);
    }

    @GetMapping("/doctor={id}")
    public ResponseEntity<Page<ConsultationListingData>> getAllConsultationsByDoctorId(
            @PathVariable Long id,
            @PageableDefault(size = 3, sort = {"dateTime"}) Pageable pageable){

        var page = service.findByDoctor(id, pageable);
        return ResponseEntity.ok(page);
    }

    // PUT
    @PutMapping("/{id}")
    public ResponseEntity<String> confirmConsultation(@PathVariable Long id){
        var result = service.confirmConsultation(id);
        return ResponseEntity.ok(result);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity deleteConsultation(@PathVariable Long id){
        service.cancelConsultation(id);
        return ResponseEntity.noContent().build();
    }
}
