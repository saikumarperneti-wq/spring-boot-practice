package com.codingshuttle.spring_boot_practice.spring_prod_ready_features.controller;

import com.codingshuttle.spring_boot_practice.spring_prod_ready_features.entity.Post;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import lombok.RequiredArgsConstructor;
import org.hibernate.envers.AuditReader;
import org.hibernate.envers.AuditReaderFactory;
import org.hibernate.envers.Audited;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/audit")
public class AuditController {

    @Autowired
    private EntityManagerFactory entityManagerFactory;

    @GetMapping("/posts/{post_id}")
    public List<Post> getRevisionsForPost(@PathVariable Long post_id){
        AuditReader reader = AuditReaderFactory.get(entityManagerFactory.createEntityManager());
        List<Number> revisions = reader.getRevisions(Post.class, post_id);
        return revisions.stream()
                .map(revisionNumber -> reader.find(Post.class, post_id, revisionNumber))
                .collect(Collectors.toList());
    }
}
