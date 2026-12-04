package com.codingshuttle.spring_boot_practice.spring_prod_ready_features.service;

import com.codingshuttle.spring_boot_practice.spring_prod_ready_features.dto.PostDTO;
import com.codingshuttle.spring_boot_practice.spring_prod_ready_features.entity.Post;
import jakarta.validation.Valid;

import java.util.List;

public interface PostService {

    List<PostDTO> getAllPosts();
    PostDTO createPost(PostDTO inputPost);
    PostDTO getPostById(Long id);

    PostDTO updatePost(@Valid PostDTO inputPost, Long id);
}
