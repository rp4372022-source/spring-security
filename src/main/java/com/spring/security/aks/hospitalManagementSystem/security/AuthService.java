package com.spring.security.aks.hospitalManagementSystem.security;

import com.spring.security.aks.hospitalManagementSystem.dto.LoginRequestDto;
import com.spring.security.aks.hospitalManagementSystem.dto.UserResponseDto;
import com.spring.security.aks.hospitalManagementSystem.entity.User;
import com.spring.security.aks.hospitalManagementSystem.error.UserAlreadyExistsException;
import com.spring.security.aks.hospitalManagementSystem.repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.HandlerExceptionResolver;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final AuthUtil authUtil;
    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private HandlerExceptionResolver exceptionResolver;

    public UserResponseDto login(LoginRequestDto request){
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.username(), request.password()
                )
        ); // we will get authenticated user or exception

        User user = (User) authentication.getPrincipal(); // return the user principle and we cast it to user

        // now we get user, but we need a jwt token
        // done in auth util
        String token = authUtil.generateAccessToken(user);

        return new UserResponseDto(user.getId(),user.getUsername(),token);
    }

    public UserResponseDto signUp(LoginRequestDto loginRequestDto) {

        if(userRepo.existsByUsername(loginRequestDto.username())){
            throw new UserAlreadyExistsException("User already exist");
        }

        User user = userRepo.save(
                new User(
                        loginRequestDto.username(),
                        passwordEncoder.encode(loginRequestDto.password())
                )
        );

        return new UserResponseDto(user.getId(), user.getUsername(), authUtil.generateAccessToken(user));
    }
}
