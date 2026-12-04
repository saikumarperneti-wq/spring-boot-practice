package com.codingshuttle.spring_boot_practice.spring_prod_ready_features.repository;

import com.codingshuttle.spring_boot_practice.spring_prod_ready_features.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<Post, Long> {
}