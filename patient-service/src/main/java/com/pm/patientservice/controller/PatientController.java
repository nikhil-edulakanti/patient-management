package com.pm.patientservice.controller;

import com.pm.patientservice.dto.PatientDTO;
import com.pm.patientservice.dto.PatientRequestDTO;
import com.pm.patientservice.dto.validators.CreatePatientValidationGroup;
import com.pm.patientservice.models.Patient;
import com.pm.patientservice.service.PatientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.groups.Default;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Tag(name = "Patient Service", description = "REST API for Patient Service")
@RestController
@RequestMapping("/patients")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService){
        this.patientService = patientService;
    }

    @GetMapping()
    @Operation(summary = "Get all patients")
    public ResponseEntity<List<PatientDTO>> getPatients() {
        List<PatientDTO> patients = patientService.getAllPatients();
        return ResponseEntity.ok().body(patients);
    }

    @PostMapping("/new")
    @Operation(summary = "Create a new patient")
    public ResponseEntity<PatientDTO> createPatient(@Validated({Default.class, CreatePatientValidationGroup.class}) @RequestBody PatientRequestDTO patientRequestDTO){
        PatientDTO patientDTO = patientService.createPatient(patientRequestDTO);
        return ResponseEntity.ok().body(patientDTO);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a patient")
    public ResponseEntity<PatientDTO> updatePatient(@PathVariable UUID id, @Validated({Default.class}
        ) @RequestBody PatientRequestDTO patientRequestDTO){
        PatientDTO patientDTO = patientService.updatePatient(id, patientRequestDTO);
        return ResponseEntity.ok().body(patientDTO);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a patient")
    public ResponseEntity<String> deletePatient(@PathVariable UUID id){
        return ResponseEntity.ok().body(patientService.deletePatient(id));

    }


}
