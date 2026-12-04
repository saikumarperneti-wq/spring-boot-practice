package com.codingshuttle.spring_boot_practice.spring_prod_ready_features.controller;

import com.codingshuttle.spring_boot_practice.spring_prod_ready_features.dto.PostDTO;
import com.codingshuttle.spring_boot_practice.spring_prod_ready_features.service.PostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    @GetMapping
    public List<PostDTO> getAllPosts(){
        return postService.getAllPosts();
    }

    @GetMapping("/{id}")
    public PostDTO getPostById(@PathVariable Long id){
        return postService.getPostById(id);
    }

    @PostMapping
    public PostDTO createPost(@RequestBody @Valid PostDTO inputPost){
        return postService.createPost(inputPost);
    }

    @PutMapping("/{id}")
    public PostDTO updatedPost(@RequestBody @Valid PostDTO inputPost,
                               @PathVariable Long id){
        return postService.updatePost(inputPost, id);
    }
}
