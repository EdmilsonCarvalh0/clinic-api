package com.medicalclinicsystem.clinic_api.api.controller;

import com.medicalclinicsystem.clinic_api.api.dto.doctor.DoctorDatailData;
import com.medicalclinicsystem.clinic_api.api.dto.doctor.DoctorRegisterData;
import com.medicalclinicsystem.clinic_api.api.dto.doctor.DoctorUpdateData;
import com.medicalclinicsystem.clinic_api.application.service.DoctorService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/doctors")
@AllArgsConstructor
public class DoctorController {

    private final DoctorService service;

    // POST
    @PostMapping
    public ResponseEntity registerDoctor(@Valid @RequestBody DoctorRegisterData dto, UriComponentsBuilder uriBuilder){
        var doctorDatailData = service.register(dto);
        var uri = uriBuilder.path("/doctors/{id}")
                .buildAndExpand(doctorDatailData.id())
                .toUri();
        return ResponseEntity.created(uri).body(doctorDatailData);
    }

    // GET
    @GetMapping
    public ResponseEntity<Page<DoctorDatailData>> getAll(@PageableDefault(size = 5, sort = {"name"}) Pageable pageable){
        var page = service.getAllDoctors(pageable);
        return ResponseEntity.ok(page);
    }

    @GetMapping("/{id}")
    public ResponseEntity getDoctor(@PathVariable Integer id){
        var doctorDatailData = service.getDoctorById(id);
        return ResponseEntity.ok(doctorDatailData);
    }

    // PUT
    @PutMapping
    public ResponseEntity updateDoctor(@RequestBody @Valid DoctorUpdateData dto){
        service.updateDoctorById(dto);
        return ResponseEntity.ok().build();
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity deleteDoctor(@PathVariable Integer id){
        service.deleteDoctorById(id);
        return ResponseEntity.noContent().build();
    }
}