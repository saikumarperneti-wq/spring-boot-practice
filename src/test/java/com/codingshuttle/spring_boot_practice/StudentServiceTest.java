package com.codingshuttle.spring_boot_practice;

import com.codingshuttle.spring_boot_practice.excercises.module3.entity.Student;
import com.codingshuttle.spring_boot_practice.excercises.module3.service.StudentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class StudentServiceTest {

    @Autowired
    StudentService studentService;

    @Test
    void testCreateStudent(){

        Student student = Student.builder()
                .name("Sai")
                .admissionRecord(null)
                .subjects(null)
                .build();

        studentService.createStudent(student);
    }

    @Test
    void testRemoveAdmissionRecordOfStudent(){
        studentService.removeAdmissionRecordOfStudent(1L);
    }

    /*@Test
    void testDeleteStudent(){
        studentService.deleteStudent(7L);
    }*/
}
