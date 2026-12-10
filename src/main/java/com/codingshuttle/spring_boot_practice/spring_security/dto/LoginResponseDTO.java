package com.codingshuttle.spring_boot_practice.spring_security.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LoginResponseDTO {

    private Long userId;
    private String accessToken;
    private String refreshToken;
}
