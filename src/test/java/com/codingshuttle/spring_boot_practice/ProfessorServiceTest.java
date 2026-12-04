package com.codingshuttle.spring_boot_practice;

import com.codingshuttle.spring_boot_practice.excercises.module3.entity.Professor;
import com.codingshuttle.spring_boot_practice.excercises.module3.repository.ProfessorRepository;
import com.codingshuttle.spring_boot_practice.excercises.module3.service.ProfessorService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class ProfessorServiceTest {

    @Autowired
    ProfessorService professorService;

    @Autowired
    ProfessorRepository professorRepository;

    @Test
    void testCreateProfessor(){
        Professor professor = Professor.builder()
                .name("Saikumar")
                .build();

        professorService.createProfessor(professor);
    }
}
