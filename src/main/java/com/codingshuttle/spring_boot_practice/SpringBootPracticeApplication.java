package com.codingshuttle.spring_boot_practice;


import com.codingshuttle.spring_boot_practice.module_1_excercise.CakeBaker;
import com.codingshuttle.spring_boot_practice.module_1_excercise.Frosting;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringBootPracticeApplication implements CommandLineRunner {

	private final CakeBaker cakeBaker;

	public SpringBootPracticeApplication(CakeBaker cakeBaker) {
		this.cakeBaker = cakeBaker;
	}

	public static void main(String[] args) {
		SpringApplication.run(SpringBootPracticeApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		cakeBaker.bakeCake();
	}
}
