package com.codingshuttle.spring_boot_practice.spring_prod_ready_features.service;

import com.codingshuttle.spring_boot_practice.spring_prod_ready_features.dto.PostDTO;
import com.codingshuttle.spring_boot_practice.spring_security.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostSecurityService {

    private final PostService postService;

    public boolean isOwnerOfPost(Long id){
        PostDTO postDTO = postService.getPostById(id);
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return postDTO.getAuthor().getId().equals(user.getId());
    }
}
