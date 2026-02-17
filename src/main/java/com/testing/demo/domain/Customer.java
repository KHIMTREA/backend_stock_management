package com.testing.demo.domain;

import jakarta.persistence.*;
import lombok.*;

@Setter
@Getter
@Table(name = "customers")
@ToString
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "customer_id")
    private Long id;

    @Column(nullable = false, unique = true, length = 36)
    private String uuid;

    @Column(nullable = false, length = 100,name = "customer_name")
    private String name;

    @Column(unique = true, length = 100,name = "customer_email")
    private String email;

    @Column(length = 20,name = "customer_phone")
    private String phone;

    @Column(columnDefinition = "TEXT",name = "customer_address")
    private String address;
}
