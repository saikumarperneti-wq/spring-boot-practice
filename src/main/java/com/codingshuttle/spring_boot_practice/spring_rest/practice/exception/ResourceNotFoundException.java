package com.codingshuttle.spring_boot_practice.spring_rest.practice.exception;

public class ResourceNotFoundException extends RuntimeException{

    public ResourceNotFoundException(String message){
        super(message);
    }
}
