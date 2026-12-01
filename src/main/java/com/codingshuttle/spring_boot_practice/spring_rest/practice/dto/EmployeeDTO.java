package com.codingshuttle.spring_boot_practice.spring_rest.practice.dto;

import com.codingshuttle.spring_boot_practice.spring_rest.practice.annotations.EmployeeRoleValidation;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDTO {

    Long id;

    @NotBlank(message = "Name should not be blank")
    @Size(min = 3, max = 15, message = "Name should be between 3 to 15 characters")
    String name;

    @Min(value = 18, message = "Age should be greater than 18")
    @Max(value = 60, message = "Age should be less than 60")
    Integer age;

    @Email(message = "Invalid Email Format")
    @NotBlank(message = "Email should not blank")
    String email;

    @AssertTrue(message = "Employee should be active")
    boolean active;

    @EmployeeRoleValidation
    String role;
}
