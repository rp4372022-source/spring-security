package com.spring.security.aks.hospitalManagementSystem.service;

import com.spring.security.aks.hospitalManagementSystem.entity.Patient;
import com.spring.security.aks.hospitalManagementSystem.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PatientService {

    private final PatientRepository patientRepository;

    public List<Patient> getAll(){

        return patientRepository.findAll();
    }
}
