package com.spring.security.aks.hospitalManagementSystem.dto;

public record UserResponseDto(
        Long id,
        String name,
        String jwt
) {
}
