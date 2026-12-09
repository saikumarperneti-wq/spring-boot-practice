package com.codingshuttle.spring_boot_practice;

import com.codingshuttle.spring_boot_practice.spring_security.entity.User;
import com.codingshuttle.spring_boot_practice.spring_security.service.JwtService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class JwtServiceTest {

    @Autowired
    JwtService jwtService;

    /*@Test
    void testGenerateToken(){

        User user = new User(3L, "sai", "saikumar", "1234");

        String token = jwtService.generateToken(user);
        System.out.println(token);

        Long id = jwtService.getIdFromToken(token);

        System.out.println(id);
    }*/
}
