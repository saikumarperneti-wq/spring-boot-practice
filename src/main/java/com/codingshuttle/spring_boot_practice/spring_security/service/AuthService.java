package com.codingshuttle.spring_boot_practice.spring_security.service;

import com.codingshuttle.spring_boot_practice.excercises.module5.entity.Session;
import com.codingshuttle.spring_boot_practice.excercises.module5.repository.SessionRepository;
import com.codingshuttle.spring_boot_practice.excercises.module5.service.SessionService;
import com.codingshuttle.spring_boot_practice.spring_security.dto.LoginDTO;
import com.codingshuttle.spring_boot_practice.spring_security.entity.User;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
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


    @Transactional
    public String login(LoginDTO loginDTO) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginDTO.getEmail(), loginDTO.getPassword()));

        User user = (User) authentication.getPrincipal();
        String token = jwtService.generateToken(user);

        Session userSession = sessionService.createOrUpdateSessionForUser(user, token);
        user.setSession(userSession);

        return token;
    }


}
