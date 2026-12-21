package com.spring.security.aks.hospitalManagementSystem.dto;

import jakarta.validation.constraints.NotBlank;

public record UserRequest(
        @NotBlank(message = "cannot be blank")
        String name,
        @NotBlank(message = "cannot be blank")
        String email,
        @NotBlank(message = "cannot be blank")
        String password
) {
}
