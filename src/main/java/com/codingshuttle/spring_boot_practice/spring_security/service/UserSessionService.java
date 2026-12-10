package com.codingshuttle.spring_boot_practice.spring_security.service;

import com.codingshuttle.spring_boot_practice.spring_security.entity.User;
import com.codingshuttle.spring_boot_practice.spring_security.entity.UserSession;
import com.codingshuttle.spring_boot_practice.spring_security.repository.UserSessionRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.web.authentication.session.SessionAuthenticationException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserSessionService {

    private final UserSessionRepository userSessionRepository;

    private final int SESSION_LIMIT = 2;


    public UserSession generateUserSession(User user, String refreshToken){

        List<UserSession> userSessions = userSessionRepository.findByUser(user);

        if(userSessions.size() == SESSION_LIMIT){
            userSessions.sort(Comparator.comparing(UserSession::getLastUsedAt));
            UserSession lastUsedUserSession = userSessions.getFirst();
            userSessionRepository.delete(lastUsedUserSession);
        }

        UserSession newUserSession = UserSession.builder()
                .refreshToken(refreshToken)
                .user(user)
                .lastUsedAt(LocalDateTime.now())
                .build();

        return userSessionRepository.save(newUserSession);
    }

    @Transactional
    public void validateRefreshToken(String refreshToken){
        UserSession userSession = userSessionRepository.findByRefreshToken(refreshToken).orElseThrow(
                () -> new SessionAuthenticationException("Session not found for refresh token: "+ refreshToken)
        );

        userSession.setLastUsedAt(LocalDateTime.now());
        userSessionRepository.save(userSession);
    }
}
