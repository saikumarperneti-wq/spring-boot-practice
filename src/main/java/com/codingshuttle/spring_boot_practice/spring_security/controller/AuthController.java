package com.codingshuttle.spring_boot_practice.spring_security.controller;

import com.codingshuttle.spring_boot_practice.spring_security.dto.LoginDTO;
import com.codingshuttle.spring_boot_practice.spring_security.dto.LoginResponseDTO;
import com.codingshuttle.spring_boot_practice.spring_security.dto.SignUpDTO;
import com.codingshuttle.spring_boot_practice.spring_security.dto.UserDTO;
import com.codingshuttle.spring_boot_practice.spring_security.service.AuthService;
import com.codingshuttle.spring_boot_practice.spring_security.service.UserService;
import com.codingshuttle.spring_boot_practice.spring_security.service.UserSessionService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final AuthService authService;


    @PostMapping("/signup")
    public ResponseEntity<UserDTO> signUp(@RequestBody SignUpDTO signUpDTO){
        return ResponseEntity.ok(userService.signUp(signUpDTO));
    }

    @PostMapping("login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginDTO loginDTO, HttpServletResponse response){
        LoginResponseDTO loginResponseDTO = authService.login(loginDTO);

        Cookie cookie = new Cookie("refreshToken", loginResponseDTO.getRefreshToken());
        cookie.setHttpOnly(true);
        response.addCookie(cookie);

        return ResponseEntity.ok(loginResponseDTO);
    }

    @PostMapping("/refresh")
    public ResponseEntity<LoginResponseDTO> refreshToken(HttpServletRequest request){

        String refreshToken = fetchRefreshToken(request);
        return  ResponseEntity.ok(authService.refreshToken(refreshToken));
    }

    @PostMapping("logout")
    public ResponseEntity<String> logout(HttpServletRequest request){
        String refreshToken = fetchRefreshToken(request);
        return ResponseEntity.ok(authService.logout(refreshToken));
    }

    private String fetchRefreshToken(HttpServletRequest request){
        return Arrays.stream(request.getCookies())
                .filter(cookie -> "refreshToken".equals(cookie.getName()))
                .findFirst()
                .map(cookie -> cookie.getValue())
                .orElseThrow(
                        () -> new AuthenticationServiceException("Refresh token not found inside the cookies")
                );
    }
}
