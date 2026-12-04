package com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.dto.response;

import com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.entity.Author;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BookResponse {
    private Long id;
    private String title;
    private LocalDate publishedOn;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Long authorId;
}
