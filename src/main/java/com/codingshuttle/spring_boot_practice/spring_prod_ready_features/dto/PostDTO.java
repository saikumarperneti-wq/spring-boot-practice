package com.codingshuttle.spring_boot_practice.spring_prod_ready_features.dto;

import com.codingshuttle.spring_boot_practice.spring_security.entity.User;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PostDTO {
    private Long id;
    @NotBlank(message = "Title cannot be blank")
    private String title;
    private String description;
    private User author;
}
