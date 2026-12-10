package com.codingshuttle.spring_boot_practice.excercises.module5.entity;

import com.codingshuttle.spring_boot_practice.spring_security.entity.User;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Session {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(nullable = false)
    @ToString.Exclude
    private User user;

    @Column(nullable = false, length = 2048)
    private String token;
}
