package com.codingshuttle.spring_boot_practice.excercises.module5.service.impl;

import com.codingshuttle.spring_boot_practice.excercises.module2.exception.ResourceNotFoundException;
import com.codingshuttle.spring_boot_practice.excercises.module5.entity.Session;
import com.codingshuttle.spring_boot_practice.excercises.module5.repository.SessionRepository;
import com.codingshuttle.spring_boot_practice.excercises.module5.service.SessionService;
import com.codingshuttle.spring_boot_practice.spring_security.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SessionServiceImpl implements SessionService {

    private final SessionRepository sessionRepository;

    public Session createOrUpdateSessionForUser(User user, String token){

        Session oldSession = user.getSession();
        if(oldSession != null){
            oldSession.setToken(token);
            return sessionRepository.save(oldSession);
        }

        Session session = Session.builder()
                .user(user)
                .token(token)
                .build();

        return sessionRepository.save(session);
    }
}
