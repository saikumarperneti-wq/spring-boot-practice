package com.codingshuttle.spring_boot_practice.excercises.module2.annotations;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class DepartmentCountValidator implements ConstraintValidator<DepartmentCountValidation, Long> {

    @Override
    public boolean isValid(Long value, ConstraintValidatorContext context) {
        if(value ==  null) return false;
        return isPrimeNumber(value);
    }

    private boolean isPrimeNumber(Long value) {
        int count = 0;
        for(int i=1; i<=value; i++){
            if(value % i ==0) count++;
        }

        return count == 2 ? true : false;
    }
}
