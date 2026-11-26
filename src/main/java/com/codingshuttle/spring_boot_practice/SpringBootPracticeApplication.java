package com.codingshuttle.spring_boot_practice;


import com.codingshuttle.spring_boot_practice.services.NotificationService;
import com.codingshuttle.spring_boot_practice.services.impl.EmailNotificationService;
import com.codingshuttle.spring_boot_practice.services.impl.SmsNotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import javax.management.Notification;
import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
public class SpringBootPracticeApplication implements CommandLineRunner {

	/*NotificationService notificationService;

	public SpringBootPracticeApplication(NotificationService notificationService) {
		this.notificationService = notificationService;
	}*/

	@Autowired
	Map<String, NotificationService> notificationServiceMap = new HashMap<>();

	public static void main(String[] args) {
		SpringApplication.run(SpringBootPracticeApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
//		 notificationService.sendMessage("Hello World!");

		for(var notificationService: notificationServiceMap.entrySet()){
			System.out.println(notificationService.getKey());
			notificationService.getValue().sendMessage("Hello");
		}
	}
}
