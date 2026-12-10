package com.codingshuttle.spring_boot_practice.spring_prod_ready_features.entity;

import com.codingshuttle.spring_boot_practice.spring_security.entity.User;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.envers.Audited;

import static org.hibernate.envers.RelationTargetAuditMode.NOT_AUDITED;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Audited
public class Post extends AuditorEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String description;

    @ManyToOne
    @Audited(targetAuditMode = NOT_AUDITED)
    @ToString.Exclude
    private User author;
}
