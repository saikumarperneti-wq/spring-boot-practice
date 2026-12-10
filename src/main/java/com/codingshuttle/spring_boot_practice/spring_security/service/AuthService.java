package com.codingshuttle.spring_boot_practice.spring_security.service;

import com.codingshuttle.spring_boot_practice.excercises.module5.entity.Session;
import com.codingshuttle.spring_boot_practice.excercises.module5.repository.SessionRepository;
import com.codingshuttle.spring_boot_practice.excercises.module5.service.SessionService;
import com.codingshuttle.spring_boot_practice.spring_security.dto.LoginDTO;
import com.codingshuttle.spring_boot_practice.spring_security.dto.LoginResponseDTO;
import com.codingshuttle.spring_boot_practice.spring_security.entity.User;
import com.codingshuttle.spring_boot_practice.spring_security.entity.UserSession;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final SessionService sessionService;
    private final UserService userService;
    private final UserSessionService userSessionService;


    @Transactional
    public LoginResponseDTO login(LoginDTO loginDTO) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginDTO.getEmail(), loginDTO.getPassword()));

        User user = (User) authentication.getPrincipal();
        String accessToken = jwtService.generateAccessToken(user);
        String refreshToken = jwtService.generateRefreshToken(user);

        userSessionService.generateUserSession(user, refreshToken);

        LoginResponseDTO loginResponseDTO = buildLoginResponseDTO(accessToken, refreshToken, user.getId());

        Session userSession = sessionService.createOrUpdateSessionForUser(user, accessToken);
        user.setSession(userSession);

        return loginResponseDTO;
    }

    public LoginResponseDTO refreshToken(String refreshToken) {

        Long userId = jwtService.getIdFromToken(refreshToken);

        userSessionService.validateRefreshToken(refreshToken);

        User user = userService.getUserById(userId);

        String accessToken = jwtService.generateAccessToken(user);
        return buildLoginResponseDTO(accessToken, refreshToken, user.getId());
    }

    private LoginResponseDTO buildLoginResponseDTO(String accessToken, String refreshToken, Long userid){
        return LoginResponseDTO.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .userId(userid)
                .build();
    }

    public String logout(String refreshToken) {
        return userSessionService.deleteUserSession(refreshToken);
    }
}
