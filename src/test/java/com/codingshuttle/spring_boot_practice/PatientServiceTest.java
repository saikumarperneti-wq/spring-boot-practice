package com.codingshuttle.spring_boot_practice;

import com.codingshuttle.spring_boot_practice.spring_data_jpa.dto.BloodGroupStats;
import com.codingshuttle.spring_boot_practice.spring_data_jpa.dto.CPatientInfo;
import com.codingshuttle.spring_boot_practice.spring_data_jpa.dto.IPatientInfo;
import com.codingshuttle.spring_boot_practice.spring_data_jpa.entity.Patient;
import com.codingshuttle.spring_boot_practice.spring_data_jpa.repository.PatientRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class PatientServiceTest {

    @Autowired
    PatientRepository patientRepository;

    @Test
    void validateProjection(){

        //List<Patient> patientList = patientRepository.findAll();

        //List<IPatientInfo> patients = patientRepository.getPatientInfo();

        //List<CPatientInfo> patients = patientRepository.getPatientInfoConcrete();

        List<BloodGroupStats> stats = patientRepository.getBloodGroupStats();

        for(var stat: stats){
            System.out.println(stat);
        }
    }

    @Test
    void validateUpdatePatientName(){
        int count = patientRepository.updatePatientName("Saikumar", 3L);
        System.out.println(count +" row(s) affected");
    }
}
