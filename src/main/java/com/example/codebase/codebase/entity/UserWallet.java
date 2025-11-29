//package com.example.codebase.codebase.entity;
//
//import jakarta.persistence.*;
//import lombok.*;
//import lombok.experimental.FieldDefaults;
//
//@Entity
//@Table(name = "user_wallets")
//@Data
//@Builder
//@NoArgsConstructor
//@AllArgsConstructor
//@FieldDefaults(level = AccessLevel.PRIVATE)
//public class UserWallet {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    Integer id;
//
//    // Quan hệ N-1 với User
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "user_id", nullable = false)
//    User user;
//
//    // Quan hệ N-1 với Wallet
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "wallet_id", nullable = false)
//    Wallet wallet;
//}