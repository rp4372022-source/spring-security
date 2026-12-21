package com.spring.security.aks.hospitalManagementSystem.repository;

import com.spring.security.aks.hospitalManagementSystem.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> {
}
