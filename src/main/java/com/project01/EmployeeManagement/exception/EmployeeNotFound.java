package com.project01.EmployeeManagement.exception;

public class EmployeeNotFound extends RuntimeException{

    public EmployeeNotFound(String message){
        super(message);
    }

}
