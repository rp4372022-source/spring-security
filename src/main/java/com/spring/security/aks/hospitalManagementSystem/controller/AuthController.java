package com.spring.security.aks.hospitalManagementSystem.controller;

import com.spring.security.aks.hospitalManagementSystem.dto.LoginRequestDto;
import com.spring.security.aks.hospitalManagementSystem.dto.LoginResponseDto;
import com.spring.security.aks.hospitalManagementSystem.dto.UserRequestDto;
import com.spring.security.aks.hospitalManagementSystem.dto.UserResponseDto;
import com.spring.security.aks.hospitalManagementSystem.security.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto loginRequestDto){
        return ResponseEntity.ok(authService.login(loginRequestDto));
    }

    @PostMapping("/signup")
    ResponseEntity<LoginResponseDto> signUp(@RequestBody LoginRequestDto loginRequestDto){
        LoginResponseDto LoginResponseDto = authService.signUp(loginRequestDto);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(LoginResponseDto.id())
                .toUri();

        return ResponseEntity.created(location).body(LoginResponseDto);
    }
}
