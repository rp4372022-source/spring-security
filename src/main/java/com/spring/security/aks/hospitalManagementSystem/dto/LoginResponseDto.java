package com.spring.security.aks.hospitalManagementSystem.dto;

public record LoginResponseDto(
        Long id,
        String name,
        String token
) {
}
