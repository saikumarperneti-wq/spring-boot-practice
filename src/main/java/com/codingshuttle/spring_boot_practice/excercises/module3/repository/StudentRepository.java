package com.codingshuttle.spring_boot_practice.excercises.module3.repository;

import com.codingshuttle.spring_boot_practice.excercises.module3.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}