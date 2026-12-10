package com.codingshuttle.spring_boot_practice.spring_prod_ready_features.service.impl;

import com.codingshuttle.spring_boot_practice.excercises.module2.exception.ResourceNotFoundException;
import com.codingshuttle.spring_boot_practice.spring_prod_ready_features.dto.PostDTO;
import com.codingshuttle.spring_boot_practice.spring_prod_ready_features.entity.Post;
import com.codingshuttle.spring_boot_practice.spring_prod_ready_features.repository.PostRepository;
import com.codingshuttle.spring_boot_practice.spring_prod_ready_features.service.PostService;
import com.codingshuttle.spring_boot_practice.spring_security.entity.User;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<PostDTO> getAllPosts() {

        return postRepository.findAll()
                .stream()
                .map(post -> modelMapper.map(post, PostDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public PostDTO createPost(PostDTO inputPost) {
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        Post post = modelMapper.map(inputPost, Post.class);
        post.setAuthor(user);
        return modelMapper.map(postRepository.save(post), PostDTO.class);
    }

    @Override
    public PostDTO getPostById(Long id) {
        Post post = postRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Post not found for Id: "+ id)
        );

        return modelMapper.map(post, PostDTO.class);
    }

    @Override
    public PostDTO updatePost(PostDTO inputPost, Long id) {

        Post existingPost = postRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Post not found for Id: "+ id)
        );
        inputPost.setId(id);
        modelMapper.map(inputPost, existingPost);
        return modelMapper.map(postRepository.save(existingPost), PostDTO.class);
    }

}
