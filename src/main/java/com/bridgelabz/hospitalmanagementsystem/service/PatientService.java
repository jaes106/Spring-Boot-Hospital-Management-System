package com.bridgelabz.hospitalmanagementsystem.service;

import com.bridgelabz.hospitalmanagementsystem.entity.Patient;
import com.bridgelabz.hospitalmanagementsystem.repository.PatientRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {

    @Autowired
    private PatientRepository repository;

    public Patient createPatient(Patient patient) {
        return repository.save(patient);
    }

    public List<Patient> getAllPatients() {
        return repository.findAll();
    }

    public Patient getPatientById(Long id) {
        return repository.findById(id).orElseThrow();
    }

    public Patient updatePatient(Long id, Patient updated) {

        Patient patient = repository.findById(id).orElseThrow();

        patient.setName(updated.getName());
        patient.setAge(updated.getAge());
        patient.setDisease(updated.getDisease());

        return repository.save(patient);
    }

    public void deletePatient(Long id) {
        repository.deleteById(id);
    }
}