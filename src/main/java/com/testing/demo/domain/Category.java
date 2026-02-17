package com.testing.demo.domain;


import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Setter
@Getter
@Table(name = "categories")
@ToString
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class Category  {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "category_id")
    private Long id;
    @Column(unique = true, length = 100)
    private String uuid;
    private String categoryName;
    @Column(name = "category_type",nullable = false) // should be create with Enum
    private String type;
    @Column(columnDefinition = "TEXT")
    private String description;

    @OneToMany(mappedBy = "category")
    private List<Product> productList;

}
