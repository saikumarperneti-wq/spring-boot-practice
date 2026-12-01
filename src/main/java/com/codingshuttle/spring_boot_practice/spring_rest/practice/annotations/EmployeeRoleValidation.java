package com.codingshuttle.spring_boot_practice.spring_rest.practice.annotations;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@Constraint(validatedBy = {
        EmployeeRoleValidator.class
})
public @interface EmployeeRoleValidation {

    String message() default "Role of the Employee should be either ADMIN or USER";

    Class<?>[] groups() default { };

    Class<? extends Payload>[] payload() default { };
}
