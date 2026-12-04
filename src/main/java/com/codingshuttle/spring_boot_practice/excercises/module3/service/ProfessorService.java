package com.codingshuttle.spring_boot_practice.excercises.module3.service;

import com.codingshuttle.spring_boot_practice.excercises.module3.entity.Professor;
import com.codingshuttle.spring_boot_practice.excercises.module3.repository.ProfessorRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProfessorService {

    private final ProfessorRepository professorRepository;

    @Transactional
    public void createProfessor(Professor professor) {
        professorRepository.save(professor);
    }
}
