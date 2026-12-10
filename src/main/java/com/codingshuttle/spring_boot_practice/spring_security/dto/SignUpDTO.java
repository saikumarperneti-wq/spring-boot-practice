package com.codingshuttle.spring_boot_practice.spring_security.dto;

import com.codingshuttle.spring_boot_practice.spring_security.enums.Role;
import lombok.Data;

import java.util.Set;

@Data
public class SignUpDTO {

    private String name;
    private String email;
    private String password;
    private int sessionLimit;
    private Set<Role> roles;
}
