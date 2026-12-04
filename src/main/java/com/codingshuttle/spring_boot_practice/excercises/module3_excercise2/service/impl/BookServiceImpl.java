package com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.service.impl;

import com.codingshuttle.spring_boot_practice.excercises.module2.exception.ResourceNotFoundException;
import com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.dto.response.BookResponse;
import com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.dto.request.BookRequest;
import com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.entity.Author;
import com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.entity.Book;
import com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.mapper.BookMapper;
import com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.repository.AuthorRepository;
import com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.repository.BookRepository;
import com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.service.BookService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final BookMapper bookMapper;

    @Override
    public BookResponse getBookById(Long id) {

        Book book = bookRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Book not found for Id: "+ id)
        );

        return bookMapper.toResponse(book);
    }

    @Override
    @Transactional
    public BookResponse createBook(BookRequest bookRequest) {
        Long authorId = bookRequest.getAuthorId();

        Author author = authorRepository.findById(authorId).orElseThrow(
                () -> new ResourceNotFoundException("Author not found for Id: "+authorId)
        );

        Book book = bookMapper.toEntity(bookRequest);

        book.setAuthor(author);
        author.addBook(book);

        Book savedBook = bookRepository.save(book);
        return bookMapper.toResponse(savedBook);
    }
}
