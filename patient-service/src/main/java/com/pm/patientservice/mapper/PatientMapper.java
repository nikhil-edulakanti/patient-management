package com.pm.patientservice.mapper;

import com.pm.patientservice.dto.PatientDTO;
import com.pm.patientservice.dto.PatientRequestDTO;
import com.pm.patientservice.models.Patient;

import java.time.LocalDate;

public class PatientMapper {

    public static PatientDTO toDTO(Patient patient){
        PatientDTO patientDTO = new PatientDTO();

        patientDTO.setId(patient.getId().toString());
        patientDTO.setName(patient.getName());
        patientDTO.setEmail(patient.getEmail());
        patientDTO.setAddress(patient.getAddress());
        patientDTO.setDateofbirth(String.valueOf(patient.getDate_of_birth()));

        return patientDTO;
    }

    public static Patient toModel(PatientRequestDTO patientRequestDTO) {
        Patient patient = new Patient();

        patient.setName(patientRequestDTO.getName());
        patient.setEmail(patientRequestDTO.getEmail());
        patient.setAddress(patientRequestDTO.getAddress());
        patient.setDate_of_birth(LocalDate.parse(patientRequestDTO.getDateofbirth()));
        patient.setRegistered_date(LocalDate.parse(patientRequestDTO.getRegisteredDate()));

        return patient;
    }

}
