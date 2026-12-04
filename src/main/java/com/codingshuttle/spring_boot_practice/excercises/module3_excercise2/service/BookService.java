package com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.service;

import com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.dto.request.BookRequest;
import com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.dto.response.BookResponse;
import jakarta.validation.Valid;

public interface BookService{
    BookResponse getBookById(Long id);

    BookResponse createBook(BookRequest bookRequest);
}
