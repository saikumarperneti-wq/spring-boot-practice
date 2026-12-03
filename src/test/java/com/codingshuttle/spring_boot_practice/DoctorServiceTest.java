package com.codingshuttle.spring_boot_practice;

import com.codingshuttle.spring_boot_practice.spring_data_jpa.entity.Doctor;
import com.codingshuttle.spring_boot_practice.spring_data_jpa.service.AppointmentService;
import com.codingshuttle.spring_boot_practice.spring_data_jpa.service.DepartmentService;
import com.codingshuttle.spring_boot_practice.spring_data_jpa.service.DoctorService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class DoctorServiceTest {

    @Autowired
    DoctorService doctorService;

    @Autowired
    AppointmentService appointmentService;

    @Autowired
    DepartmentService departmentService;

    @Test
    void testDeleteDoctor(){

    }
}
