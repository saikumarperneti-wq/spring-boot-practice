package com.codingshuttle.spring_boot_practice.excercises.module2.annotations;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@Constraint(validatedBy = { DepartmentCountValidator.class})
public @interface DepartmentCountValidation {

    String message() default "Number of People in the Department should be a Prime Number";

    Class<?>[] groups() default { };

    Class<? extends Payload>[] payload() default { };
}
