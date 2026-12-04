package com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.contoller;

import com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.dto.request.AuthorRequest;
import com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.dto.response.AuthorResponse;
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
public class AuthorController {

    private final BookService bookService;
    private final AuthorService authorService;

    @PostMapping("/author")
    public ResponseEntity<AuthorResponse> createAuthor(@RequestBody @Valid AuthorRequest authorRequest){
        return new ResponseEntity<>(authorService.createAuthor(authorRequest), HttpStatus.CREATED);
    }

    @GetMapping("/author/{id}")
    public ResponseEntity<AuthorResponse> getAuthorById(@PathVariable Long id){
        return ResponseEntity.ok(authorService.
                getAuthorById(id));
    }
}
