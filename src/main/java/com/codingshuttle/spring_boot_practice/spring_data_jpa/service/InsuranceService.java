package com.codingshuttle.spring_boot_practice.spring_data_jpa.service;

import com.codingshuttle.spring_boot_practice.spring_data_jpa.entity.Insurance;
import com.codingshuttle.spring_boot_practice.spring_data_jpa.entity.Patient;
import com.codingshuttle.spring_boot_practice.spring_data_jpa.repository.InsuranceRepository;
import com.codingshuttle.spring_boot_practice.spring_data_jpa.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InsuranceService {

    private final PatientRepository patientRepository;
    private final InsuranceRepository insuranceRepository;

    @Transactional
    public void createInsurance(Insurance insurance, Long patientId){
        Patient patient = patientRepository.findById(patientId).orElseThrow();
        patient.setInsurance(insurance);
    }

    @Transactional
    public void deleteInsurance(Long id){

        Insurance insurance = insuranceRepository.findById(id).orElseThrow();
        Patient patient = insurance.getPatient();

        if(patient != null){
            patient.setInsurance(null);
            insurance.setPatient(null);
            patientRepository.save(patient);
        }

        insuranceRepository.deleteById(id);
    }
}
