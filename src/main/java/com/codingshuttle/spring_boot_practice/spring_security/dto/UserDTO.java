package com.codingshuttle.spring_boot_practice.spring_security.dto;

import lombok.Data;

@Data
public class UserDTO {

    private String name;
    private String email;
    private String password;
    private int sessionLimit;
}
