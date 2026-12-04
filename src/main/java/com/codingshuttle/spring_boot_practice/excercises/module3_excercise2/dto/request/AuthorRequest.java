package com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthorRequest {
    @NotBlank(message = "Author name cannot be blank")
    @Size(min = 2, max = 50, message = "Length of author name should be between 2 to 50")
    private String name;

    @Email(message = "Invalid email format")
    @NotBlank(message = "Author email cannot be blank")
    private String email;
}
