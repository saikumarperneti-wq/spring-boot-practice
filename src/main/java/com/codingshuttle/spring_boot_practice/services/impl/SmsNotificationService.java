package com.codingshuttle.spring_boot_practice.services.impl;

import com.codingshuttle.spring_boot_practice.services.NotificationService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@Qualifier("smsNotification")
//@ConditionalOnProperty(name="notification.type", havingValue = "sms")
public class SmsNotificationService implements NotificationService {

    @Override
    public void sendMessage(String message) {
        System.out.println("Sending SMS: "+ message);
    }
}
