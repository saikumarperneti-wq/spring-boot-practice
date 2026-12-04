package com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.mapper;

import com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.dto.request.BookRequest;
import com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.dto.response.BookResponse;
import com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.entity.Book;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface BookMapper {

    @Mapping(source = "author.id", target = "authorId")
    BookResponse toResponse(Book book);

    List<BookResponse> toResponseList(List<Book> books);

    @Mapping(target = "author", ignore = true)
    Book toEntity(BookRequest bookRequest);
}
