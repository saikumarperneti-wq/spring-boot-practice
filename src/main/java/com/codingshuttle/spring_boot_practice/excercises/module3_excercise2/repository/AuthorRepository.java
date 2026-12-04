package com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.repository;

import com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<Author, Long> {
}