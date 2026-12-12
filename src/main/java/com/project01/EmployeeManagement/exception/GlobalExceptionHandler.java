package com.project01.EmployeeManagement.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EmailOrPhoneAlreadyExist.class)
    public ResponseEntity<Map<String,String>> handleEmailOrPhoneAlreadyExist(EmailOrPhoneAlreadyExist ex){

        Map<String ,String> response = new HashMap<>();

        response.put("timestamp" , LocalDateTime.now().toString());
        response.put("message" , ex.getMessage());
        response.put("status" , "409");

        return new ResponseEntity<>(response, HttpStatus.CONFLICT);

    }


//    public ResponseEntity<Map<String,String>> handleValidation()

    public ResponseEntity<Map<String , String>>

}
