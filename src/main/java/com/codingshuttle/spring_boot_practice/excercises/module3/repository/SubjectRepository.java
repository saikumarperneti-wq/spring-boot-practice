package com.codingshuttle.spring_boot_practice.excercises.module3.repository;

import com.codingshuttle.spring_boot_practice.excercises.module3.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubjectRepository extends JpaRepository<Subject, Long> {
}