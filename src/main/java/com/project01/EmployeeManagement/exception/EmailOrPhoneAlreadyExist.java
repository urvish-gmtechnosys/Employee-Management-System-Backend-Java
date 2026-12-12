package com.project01.EmployeeManagement.exception;

public class EmailOrPhoneAlreadyExist extends RuntimeException{

    public EmailOrPhoneAlreadyExist(String message){
        super(message);
    }

}
