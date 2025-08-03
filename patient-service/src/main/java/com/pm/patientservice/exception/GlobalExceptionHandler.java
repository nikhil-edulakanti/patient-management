package com.pm.patientservice.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;

@ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<HashMap<String,String>> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex){

        HashMap<String,String> errorMap = new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(fieldError -> {
            errorMap.put(fieldError.getField(),fieldError.getDefaultMessage());
        });
        return ResponseEntity.badRequest().body(errorMap);
    }
    @ExceptionHandler(EmailAlreadyExistsException.class)
    public ResponseEntity<HashMap<String,String>> handleEmailAlreadyExistsException(EmailAlreadyExistsException ex){
        log.warn("Email already exists exception: {}",ex.getMessage());
        HashMap<String, String> errorMap = new HashMap<>();
        errorMap.put("message","Email already exists");
        return ResponseEntity.badRequest().body(errorMap);
    }

    @ExceptionHandler(PatientNotFoundException.class)
    public ResponseEntity<HashMap<String, String>> handlePatientNotFoundException(PatientNotFoundException ex){
        log.warn("Not Found exception: {}",ex.getMessage());
        HashMap<String, String> errorMap = new HashMap<>();
        errorMap.put("message","Patient not found");
        return ResponseEntity.badRequest().body(errorMap);
    }
}
