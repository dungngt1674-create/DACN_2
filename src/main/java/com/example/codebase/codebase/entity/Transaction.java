package com.example.codebase.codebase.entity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.Date;

@Entity
@Data
@Builder
@Table(name = "transactions")
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;

    String idFE;

    // 1-1 với Category
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    Category category;

    // 1-1 với Wallet
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "wallet_id", nullable = false)
    Wallet wallet;

    double amount;

    @Temporal(TemporalType.DATE)
    Date date;

    @Column(columnDefinition = "TEXT")
    String note;

    String image;

    @PrePersist
    protected void onCreate() {
        if (date == null) {
            date = new Date();
        }
    }



}