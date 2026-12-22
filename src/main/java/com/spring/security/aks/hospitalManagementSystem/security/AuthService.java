package com.spring.security.aks.hospitalManagementSystem.security;

import com.spring.security.aks.hospitalManagementSystem.dto.LoginRequestDto;
import com.spring.security.aks.hospitalManagementSystem.dto.LoginResponseDto;
import com.spring.security.aks.hospitalManagementSystem.dto.UserRequestDto;
import com.spring.security.aks.hospitalManagementSystem.dto.UserResponseDto;
import com.spring.security.aks.hospitalManagementSystem.entity.User;
import com.spring.security.aks.hospitalManagementSystem.repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final AuthUtil authUtil;
    private final UserRepo userRepo;

    public LoginResponseDto login(LoginRequestDto request){
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.username(), request.password()
                )
        ); // we will get authenticated user or exception

        User user = (User) authentication.getPrincipal(); // return the user principle and we cast it to user

        // now we get user but we need a jwt token
        // done in auth util
        String token = authUtil.generateAccessToken(user);

        return new LoginResponseDto(user.getId(),user.getUsername(),token);
    }

    public LoginResponseDto signUp(LoginRequestDto loginRequestDto) {
        User user = userRepo.save(new User(loginRequestDto.username(), loginRequestDto.password()));

        return new LoginResponseDto(user.getId(), user.getUsername(), authUtil.generateAccessToken(user));
    }
}
