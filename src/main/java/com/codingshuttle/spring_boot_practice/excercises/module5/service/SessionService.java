package com.codingshuttle.spring_boot_practice.excercises.module5.service;

import com.codingshuttle.spring_boot_practice.excercises.module5.entity.Session;
import com.codingshuttle.spring_boot_practice.spring_security.entity.User;

public interface SessionService {

    Session createOrUpdateSessionForUser(User user, String token);
}
