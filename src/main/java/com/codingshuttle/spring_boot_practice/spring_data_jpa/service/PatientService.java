package com.codingshuttle.spring_boot_practice.spring_data_jpa.service;

import com.codingshuttle.spring_boot_practice.spring_data_jpa.entity.Insurance;
import com.codingshuttle.spring_boot_practice.spring_data_jpa.entity.Patient;
import com.codingshuttle.spring_boot_practice.spring_data_jpa.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;

    @Transactional
    public void validatePatient(){

        Patient p1 = patientRepository.findById(1L).orElseThrow();
        Patient p2 = patientRepository.findById(1L).orElseThrow();

        System.out.println(p1);
        System.out.println(p2);

        System.out.println(p1==p2);

        p1.setGender("FEMALE");
    }

    @Transactional
    public void deletePatient(Long id){
        Patient patient = patientRepository.findById(id).orElseThrow();
        patientRepository.delete(patient);
    }

    @Transactional
    public void removeInsuranceOfPatient(long patientId) {
        Patient patient = patientRepository.findById(patientId).orElseThrow();
        patient.setInsurance(null);
    }
}
