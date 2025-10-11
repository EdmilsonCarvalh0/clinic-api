package com.medicalclinicsystem.clinic_api.domain.model.entities;

import com.medicalclinicsystem.clinic_api.application.service.consultation.ConsultationStateConverter;
import com.medicalclinicsystem.clinic_api.application.service.consultation.state.ConsultationState;
import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.AppointmentDateTime;
import jakarta.persistence.*;
import lombok.*;


@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table (name = "consultations")
@Entity (name = "consultation")
public class Consultation{
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn (name = "patient_id")
    private Patient patient;

    @ManyToOne
    @JoinColumn (name = "doctor_id")
    private Doctor doctor;

    private AppointmentDateTime appointmentDateTime;

    @Convert(converter = ConsultationStateConverter.class)
    private ConsultationState state;

    public Consultation(Patient patient, Doctor doctor, AppointmentDateTime appointmentDateTime){
        this.appointmentDateTime = appointmentDateTime;
        this.doctor = doctor;
        this.patient = patient;
    }

    public void changeState(ConsultationState consultationState){
        this.state = consultationState;
    }
}