package com.spring.security.aks.hospitalManagementSystem.controller;

import com.spring.security.aks.hospitalManagementSystem.entity.Patient;
import com.spring.security.aks.hospitalManagementSystem.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final PatientRepository patientRepository;

    @GetMapping("/dashboard")
    public String adminDashboard() {
        return "Welcome to the Admin Dashboard!";
    }

    @GetMapping("/users")
    public String manageUsers() {
        return "Admin: Managing all hospital users.";
    }

    @GetMapping("/patients")
    public List<Patient> getAllPatients() {
        return patientRepository.findAll(); // Automatically serialized to JSON
    }
}
