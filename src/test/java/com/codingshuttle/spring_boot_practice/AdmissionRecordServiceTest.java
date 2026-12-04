package com.codingshuttle.spring_boot_practice;

import com.codingshuttle.spring_boot_practice.excercises.module3.entity.AdmissionRecord;
import com.codingshuttle.spring_boot_practice.excercises.module3.service.AdmissionRecordService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;

@SpringBootTest
public class AdmissionRecordServiceTest {

    @Autowired
    AdmissionRecordService admissionRecordService;

    @Test
    void testCreateAdmissionRecord(){

        AdmissionRecord admissionRecord = AdmissionRecord.builder()
                .fees(BigDecimal.valueOf(10000))
                .build();

        admissionRecordService.createAdmissionRecord(admissionRecord, 7L);
    }
}
