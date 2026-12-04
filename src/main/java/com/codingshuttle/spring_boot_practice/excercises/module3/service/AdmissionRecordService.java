package com.codingshuttle.spring_boot_practice.excercises.module3.service;

import com.codingshuttle.spring_boot_practice.excercises.module3.entity.AdmissionRecord;
import com.codingshuttle.spring_boot_practice.excercises.module3.entity.Student;
import com.codingshuttle.spring_boot_practice.excercises.module3.repository.StudentRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AdmissionRecordService {

    private final StudentRepository studentRepository;

    @Transactional
    public void createAdmissionRecord(AdmissionRecord admissionRecord, long studentId) {
        Student student = studentRepository.findById(studentId).orElseThrow();
        student.setAdmissionRecord(admissionRecord);
        admissionRecord.setStudent(student);
    }
}
