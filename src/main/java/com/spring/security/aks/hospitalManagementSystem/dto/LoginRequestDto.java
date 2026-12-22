package com.spring.security.aks.hospitalManagementSystem.dto;

public record LoginRequestDto(
        String username,
        String password
) {
}
