package com.testing.demo.domain;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Setter
@Getter
@Table(name = "products")
@ToString
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id",nullable = false)
    private Long id;
    @Column(unique = true, length = 100)
    private String uuid;

    @Column(name = "product_name", nullable = false)
    private String productName;

    @Column(unique = true, length = 100,name = "product_sku")
    private String sku;

    @Column(unique = true, length = 100)
    private String barcode;// configure not yet

    // FK → category table
    @ManyToOne()
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @OneToMany(mappedBy = "product")
    private List<SaleDetail> saleDetails;

    private String unit;

    @Column(name = "cost_price")
    private BigDecimal costPrice;

    @Column(name = "selling_price")
    private BigDecimal sellingPrice;

    @Column(name = "reorder_level")
    private Integer reorderLevel;


    private Boolean status;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
