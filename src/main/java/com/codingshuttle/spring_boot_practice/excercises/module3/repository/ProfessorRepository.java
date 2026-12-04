package com.codingshuttle.spring_boot_practice.excercises.module3.repository;

import com.codingshuttle.spring_boot_practice.excercises.module3.entity.Professor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfessorRepository extends JpaRepository<Professor, Long> {
}