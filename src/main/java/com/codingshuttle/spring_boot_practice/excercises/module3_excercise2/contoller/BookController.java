package com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.contoller;

import com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.dto.request.BookRequest;
import com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.dto.response.BookResponse;
import com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.service.AuthorService;
import com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/app/library")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;
    private final AuthorService authorService;

    @PostMapping("/book")
    public ResponseEntity<BookResponse> createBook(@RequestBody @Valid BookRequest bookRequest){
        return new ResponseEntity<>(bookService.createBook(bookRequest), HttpStatus.CREATED);
    }

    @GetMapping("/book/{id}")
    public ResponseEntity<BookResponse> getBookById(@PathVariable Long id){
        return ResponseEntity.ok(bookService.getBookById(id));
    }
}
