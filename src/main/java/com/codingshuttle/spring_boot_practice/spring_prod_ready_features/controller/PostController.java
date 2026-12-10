package com.codingshuttle.spring_boot_practice.spring_prod_ready_features.controller;

import com.codingshuttle.spring_boot_practice.spring_prod_ready_features.dto.PostDTO;
import com.codingshuttle.spring_boot_practice.spring_prod_ready_features.service.PostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    @GetMapping
    @Secured("ROLE_USER, ROLE_CREATOR, ROLE_ADMIN")
    public List<PostDTO> getAllPosts(){
        System.out.println("In getAllPosts");

        return postService.getAllPosts();
    }

    //@PreAuthorize("hasRole('USER') OR hasAnyRole('CREATOR', 'ADMIN')")
    @GetMapping("/{id}")
    @PreAuthorize("@postSecurityService.isOwnerOfPost(#id)")
    public PostDTO getPostById(@PathVariable Long id){
        return postService.getPostById(id);
    }

    @PostMapping
    @PreAuthorize("hasAuthority('POST_CREATE') OR hasAnyAuthority('POST_UPDATE', 'POST_DELETE')")
    public PostDTO createPost(@RequestBody @Valid PostDTO inputPost){
        return postService.createPost(inputPost);
    }

    @PutMapping("/{id}")
    public PostDTO updatedPost(@RequestBody @Valid PostDTO inputPost,
                               @PathVariable Long id){
        return postService.updatePost(inputPost, id);
    }
}
