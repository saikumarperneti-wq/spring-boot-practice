package com.codingshuttle.spring_boot_practice.spring_rest.practice.annotations;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.List;

public class EmployeeRoleValidator implements ConstraintValidator<EmployeeRoleValidation, String> {

    @Override
    public boolean isValid(String inputRole, ConstraintValidatorContext context) {
        if(inputRole == null) return false;
        List<String> roles = List.of("ADMIN", "USER");
        return roles.contains(inputRole);
    }
}
