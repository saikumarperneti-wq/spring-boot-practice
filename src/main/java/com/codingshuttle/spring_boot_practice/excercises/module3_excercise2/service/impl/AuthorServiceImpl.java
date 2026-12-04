package com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.service.impl;

import com.codingshuttle.spring_boot_practice.excercises.module2.exception.ResourceNotFoundException;
import com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.dto.request.AuthorRequest;
import com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.dto.response.AuthorResponse;
import com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.dto.response.BookResponse;
import com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.entity.Author;
import com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.mapper.AuthorMapper;
import com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.repository.AuthorRepository;
import com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.repository.BookRepository;
import com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.service.AuthorService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;
    private final AuthorMapper authorMapper;

    @Override
    @Transactional
    public AuthorResponse createAuthor(AuthorRequest authorRequest) {

        Author savedAuthor = authorRepository.save(authorMapper.toRequest(authorRequest));
        return authorMapper.toResponse(savedAuthor);
    }

    @Override
    public AuthorResponse getAuthorById(Long id) {
        Author author = authorRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Author id not found for Id: "+ id)
        );
        return authorMapper.toResponse(author);
    }
}
