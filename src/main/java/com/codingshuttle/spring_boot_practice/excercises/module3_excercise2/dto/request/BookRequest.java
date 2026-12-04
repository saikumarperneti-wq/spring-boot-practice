package com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BookRequest {

    @NotBlank(message = "Book title cannot be blank")
    @Size(min = 2, max = 150, message = "Length of the book name should be between 2 to 150")
    private String title;

    @PastOrPresent(message = "Published On date cannot be a future date")
    private LocalDate publishedOn;

    private Long authorId;
}
