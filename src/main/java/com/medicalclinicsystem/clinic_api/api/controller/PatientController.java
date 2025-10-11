package com.medicalclinicsystem.clinic_api.api.controller;

import com.medicalclinicsystem.clinic_api.api.dto.patient.PatientListingData;
import com.medicalclinicsystem.clinic_api.api.dto.patient.PatientRegisterData;
import com.medicalclinicsystem.clinic_api.api.dto.patient.PatientUpdateData;
import com.medicalclinicsystem.clinic_api.application.service.PatientService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/patients")
@AllArgsConstructor
public class PatientController {

    private final PatientService service;

    // POST
    @PostMapping
    public ResponseEntity registerPatient(@RequestBody @Valid PatientRegisterData dto, UriComponentsBuilder uriBuilder){
        var patientDataildata = service.registerPatient(dto);
        var uri = uriBuilder.path("/patients/{id}")
                .buildAndExpand(patientDataildata.id())
                .toUri();
        return ResponseEntity.created(uri).body(patientDataildata);
    }

    // GET
    @GetMapping
    public ResponseEntity<Page<PatientListingData>> getAll(@PageableDefault(size = 5, sort = {"name"}) Pageable pageable){
        var page = service.getAllPatients(pageable);
        return ResponseEntity.ok(page);
    }

    @GetMapping("/{id}")
    public ResponseEntity getPatient(@PathVariable Integer id){
        var patientDatailData = service.getPatient(id);
        return ResponseEntity.ok(patientDatailData);
    }

    // PUT
    @PutMapping
    public ResponseEntity updatePatient(@RequestBody @Valid PatientUpdateData dto){
        service.updatePatientById(dto);
        return ResponseEntity.ok().build();
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity deletePatient(@PathVariable Integer id){
        service.deletePatientById(id);
        return ResponseEntity.noContent().build();
    }
}