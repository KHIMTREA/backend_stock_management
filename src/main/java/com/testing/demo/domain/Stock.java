package com.testing.demo.domain;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Setter
@Getter
@Table(name = "stocks")
@ToString
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class Stock {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "stock_id")
    private Long id;
    @Column(unique = true, length = 100)
    private String uuid;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product; // FK → product table

    @Enumerated(EnumType.STRING)
    @Column(name = "movement_type", nullable = false)
    private MovementType movementType;

    @Column(nullable = false)
    private Integer qty;
    @Enumerated(EnumType.STRING)
    @Column(name = "reference", nullable = false)
    private Referance reference; // PO, SO, ADJ

    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
