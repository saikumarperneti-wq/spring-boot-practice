package com.codingshuttle.spring_boot_practice;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

//@Component
//@Service
//@Controller
public class PaymentService {

    public void pay(){
        //System.out.println("paying...");
    }

    @PostConstruct
    public void afterInit(){
        //System.out.println("Before payment...");
    }

    @PreDestroy
    public void beforeDestroy(){
       // System.out.println("After payment...");
    }
}
