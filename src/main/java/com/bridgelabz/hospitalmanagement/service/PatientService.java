package com.bridgelabz.hospitalmanagement.service;

import com.bridgelabz.hospitalmanagement.entity.Patient;
import com.bridgelabz.hospitalmanagement.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;

    public Patient create(Patient patient) {
        return patientRepository.save(patient);
    }

    public List<Patient> getAll() {
        return patientRepository.findAll();
    }

    public Patient getById(Long id) {
        return patientRepository.findById(id).orElseThrow();
    }

    public Patient update(Long id, Patient patient) {
        Patient existing = getById(id);
        existing.setName(patient.getName());
        existing.setAge(patient.getAge());
        existing.setGender(patient.getGender());
        existing.setDisease(patient.getDisease());
        existing.setAddress(patient.getAddress());
        existing.setPhoneNumber(patient.getPhoneNumber());

        return patientRepository.save(existing);
    }

    public void delete(Long id) {
        patientRepository.deleteById(id);
    }
}