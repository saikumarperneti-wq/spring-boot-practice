package com.codingshuttle.spring_boot_practice.spring_data_jpa.controller;

import com.codingshuttle.spring_boot_practice.spring_data_jpa.entity.Product;
import com.codingshuttle.spring_boot_practice.spring_data_jpa.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = "/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductRepository productRepository;

    private final int PAGE_SIZE = 2;

    @GetMapping
    public List<Product> getAllProducts(
            @RequestParam(defaultValue = "") String title,
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "id") String sortBy){
        //return productRepository.findAll(Sort.by(Sort.Direction.ASC, sortBy));

        /*return productRepository.findAll(Sort.by(
                Sort.Order.desc(sortBy),
                Sort.Order.desc("price")
        ));*/

        //return productRepository.findAll(Sort.by(sortBy).descending());

        /*Pageable pageable = PageRequest.of(pageNumber, PAGE_SIZE, Sort.by(sortBy));
        return productRepository.findAll(pageable);*/

        return productRepository.findByTitle(title,
                PageRequest.of(pageNumber, PAGE_SIZE, Sort.by(sortBy))).getContent();
    }

}
