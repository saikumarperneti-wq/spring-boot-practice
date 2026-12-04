package com.codingshuttle.spring_boot_practice.excercises.module3.service;

import com.codingshuttle.spring_boot_practice.excercises.module3.entity.Student;
import com.codingshuttle.spring_boot_practice.excercises.module3.repository.StudentRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;

    public void createStudent(Student student) {

        studentRepository.save(student);
    }

    @Transactional
    public void removeAdmissionRecordOfStudent(long studentId) {
        Student student = studentRepository.findById(studentId).orElseThrow();
        student.setAdmissionRecord(null);
    }

    @Transactional
    public void deleteStudent(long studentId) {
        studentRepository.deleteById(studentId);
    }
}
