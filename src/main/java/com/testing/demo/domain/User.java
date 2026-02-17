//package com.testing.demo.domain;
//
//import jakarta.persistence.*;
//import lombok.*;
//
//@Setter
//@Getter
//@Table(name = "users")
//@ToString
//@Entity
//@NoArgsConstructor
//@AllArgsConstructor
//public class User {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//    @Column(unique = true, length = 100)
//    private String uuid;
//    private String username;
//    private String email;
//    private String password;
//    private String rawPassword;
//
//    private String phone;
//
//    private String avatar;
//
//    private String address;
//
//    private boolean isAccountNonExpired;
//    private boolean isAccountNonLocked;
//    private boolean isCredentialsNonExpired;
//
//    private Boolean isDeleted;
//    private Boolean isChangePassword;
//    @Enumerated(EnumType.STRING)
//    @Column(name = "role_id", nullable = false)
//    private Role role; // PO, SO, ADJ
//
//
//
//}
