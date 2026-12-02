package com.codingshuttle.spring_boot_practice.spring_data_jpa.repository;

import com.codingshuttle.spring_boot_practice.spring_data_jpa.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findDistinctByTitle(String title);

    List<Product> findBySkuAndTitle(String sku, String title);

    List<Product> findBySkuOrTitle(String sku, String title);

    List<Product> findByTitleLike(String title);

    List<Product> findBySkuContaining(String sku);

    @Query("select p from Product p where p.title=:title and p.sku=:sku")
    List<Product> getProductsByTitleAndSku(String title, String sku);

    Page<Product> findByTitle(String title, PageRequest of);
}
