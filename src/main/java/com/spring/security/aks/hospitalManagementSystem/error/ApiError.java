package com.spring.security.aks.hospitalManagementSystem.error;

import lombok.Getter;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Getter
public class ApiError {
    private LocalDateTime time;
    private String error;
    private HttpStatus httpStatus;

    ApiError(){
        this.time = LocalDateTime.now();
    }

    public ApiError(String error, HttpStatus httpStatus){
        this();
        this.error = error;
        this.httpStatus = httpStatus;
    }
}
