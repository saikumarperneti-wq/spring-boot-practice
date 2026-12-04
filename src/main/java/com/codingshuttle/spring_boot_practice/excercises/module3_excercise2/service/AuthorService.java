package com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.service;

import com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.dto.request.AuthorRequest;
import com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.dto.response.AuthorResponse;
import com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.dto.response.BookResponse;
import jakarta.validation.Valid;

public interface AuthorService {
    AuthorResponse createAuthor(AuthorRequest authorRequest);
    AuthorResponse getAuthorById(Long id);
}
