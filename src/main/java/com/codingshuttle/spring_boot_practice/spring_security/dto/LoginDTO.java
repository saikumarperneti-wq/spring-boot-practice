package com.codingshuttle.spring_boot_practice.spring_security.dto;

import lombok.Data;

@Data
public class LoginDTO {
    private String email;
    private String password;
}
