package com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.repository;

import com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
}