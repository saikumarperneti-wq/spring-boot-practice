package com.codingshuttle.spring_boot_practice;

import com.codingshuttle.spring_boot_practice.spring_data_jpa.entity.Insurance;
import com.codingshuttle.spring_boot_practice.spring_data_jpa.service.InsuranceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

@SpringBootTest
public class InsuranceServiceTest {

    @Autowired
    InsuranceService insuranceService;

    @Test
    void testCreateInsurance(){
        Insurance insurance = Insurance.builder()
                .provider("ICICI")
                .insuranceNumber("ICICI00564598")
                .validUntil(LocalDate.of(2028, 1, 1))
                .build();

        insuranceService.createInsurance(insurance, 13L);
    }

    @Test
    void testDeleteInsurance(){
       insuranceService.deleteInsurance(1L);
    }
}
