package com.codingshuttle.spring_boot_practice.excercises.module2.exception;

public class ResourceNotFoundException extends RuntimeException{

    public ResourceNotFoundException(String message){
        super(message);
    }
}
