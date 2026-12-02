package com.codingshuttle.spring_boot_practice.spring_data_jpa.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(
        name ="products",
        uniqueConstraints = {
                @UniqueConstraint(name="sku_unique", columnNames = {"item_id"}),
                @UniqueConstraint(name="title_price_unique", columnNames = {"title", "price"})
        },
        indexes = {
                @Index(name = "item_id_index", columnList = "item_id")
        }
)
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "item_id", nullable = false, length = 20)
    private String sku;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private BigDecimal price;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
