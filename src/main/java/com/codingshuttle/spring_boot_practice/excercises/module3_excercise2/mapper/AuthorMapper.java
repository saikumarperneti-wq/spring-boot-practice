package com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.mapper;

import com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.dto.request.AuthorRequest;
import com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.dto.response.AuthorResponse;
import com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.entity.Author;
import com.codingshuttle.spring_boot_practice.excercises.module3_excercise2.entity.Book;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
uses = BookMapper.class)
public interface AuthorMapper {

    AuthorResponse toResponse(Author author);
    Author toRequest(AuthorRequest authorRequest);
}
