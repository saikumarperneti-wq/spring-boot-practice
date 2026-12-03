package com.codingshuttle.spring_boot_practice;

import com.codingshuttle.spring_boot_practice.spring_data_jpa.entity.Insurance;
import com.codingshuttle.spring_boot_practice.spring_data_jpa.entity.Patient;
import com.codingshuttle.spring_boot_practice.spring_data_jpa.repository.*;
import com.codingshuttle.spring_boot_practice.spring_data_jpa.service.PatientService;
import com.codingshuttle.spring_boot_practice.spring_data_jpa.dto.BloodGroupStats;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class PatientServiceTest {

    @Autowired
    PatientRepository patientRepository;

    @Autowired
    PatientService patientService;

    @Autowired
    InsuranceRepository insuranceRepository;

    @Autowired
    DoctorRepository doctorRepository;

    @Autowired
    DepartmentRepository departmentRepository;

    @Autowired
    AppointmentRepository appointmentRepository;

    @Test
    void contextLoads() {
    }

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

    @Test
    void validatePersistenceContext(){
        patientService.validatePatient();
    }

    @Test
    void testDeletePatient(){
        patientService.deletePatient(12L);
    }

    @Test
    void testRemoveInsuranceOfPatient(){
        patientService.removeInsuranceOfPatient(13L);
    }

    @Test
    void testGetAllPatients(){
        //List<Patient> patients = patientRepository.findAll(); N+1 Problem with EAGER LOADING
        List<Patient> patients = patientRepository.getAllPatientsInfo(); //Resolving N+1 Problem with JPQL
        for(Patient p: patients){
            System.out.println(p);
        }
    }
}
