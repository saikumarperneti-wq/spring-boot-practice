package com.codingshuttle.spring_boot_practice;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    PaymentService paymentService(){
        //System.out.println("Creating the bean now....");
        return new PaymentService();
    }
}
