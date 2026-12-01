package com.codingshuttle.spring_boot_practice.excercises.module2.dto;

import com.codingshuttle.spring_boot_practice.excercises.module2.annotations.DepartmentCountValidation;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;

@Data
public class DepartmentDTO {

    @NotBlank(message = "Department Title should not be blank")
    @Size(min = 3, max =15, message = "Department Title length should be between 3 to 15")
    private String title;

    @AssertTrue(message = "Department must be active")
    private boolean isActive;

    @FutureOrPresent(message = "Department cannot be created with Past date")
    private LocalDate createdAt;

    @DepartmentCountValidation
    private Long count;
}
