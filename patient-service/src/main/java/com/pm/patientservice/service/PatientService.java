package com.pm.patientservice.service;

import com.pm.patientservice.dto.PatientDTO;
import com.pm.patientservice.dto.PatientRequestDTO;
import com.pm.patientservice.exception.EmailAlreadyExistsException;
import com.pm.patientservice.exception.PatientNotFoundException;
import com.pm.patientservice.mapper.PatientMapper;
import com.pm.patientservice.models.Patient;
import com.pm.patientservice.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class PatientService {

    private final PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public List<PatientDTO> getAllPatients(){
        List<Patient> patients = patientRepository.findAll();
        return patients.stream().map(PatientMapper::toDTO).toList();
    }

    public PatientDTO createPatient(PatientRequestDTO patientdto){
        if(patientRepository.existsByEmail(patientdto.getEmail())){
            throw new EmailAlreadyExistsException("A patient with this email "+
                    patientdto.getEmail() + " already exists");
        }
        Patient newPatient = patientRepository.save(PatientMapper.toModel(patientdto));
        return PatientMapper.toDTO(newPatient);

    }

    public PatientDTO updatePatient(UUID id, PatientRequestDTO patientdto){

        Patient foundPatient = patientRepository.findById(id).orElseThrow(
                ()-> new PatientNotFoundException("Patient with id " + id + " not found"));
        if(patientRepository.existsByEmailAndIdNot(patientdto.getEmail(),id)){
            throw new EmailAlreadyExistsException("A patient with this email "+
                    patientdto.getEmail() + " already exists");
        }

        foundPatient.setName(patientdto.getName());
        foundPatient.setEmail(patientdto.getEmail());
        foundPatient.setDate_of_birth(LocalDate.parse(patientdto.getDateofbirth()));
        foundPatient.setAddress(patientdto.getAddress());
        Patient updatedPatient = patientRepository.save(foundPatient);
        return PatientMapper.toDTO(updatedPatient);
    }

    public String deletePatient(UUID id) {
        Patient foundPatient = patientRepository.findById(id).orElseThrow(
                ()-> new PatientNotFoundException("Patient with id " + id + " not found"));
        patientRepository.delete(foundPatient);
        return "Patient with id " + id + " deleted successfully";
    }
}
