package com.example.codebase.codebase.entity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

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

    @OneToMany(mappedBy = "transaction", cascade = CascadeType.ALL, orphanRemoval = true)
//    cascade = ALL → tự động lưu TransactionImage khi save Transaction
//orphanRemoval = true → xóa ảnh khi remove khỏi list
    private List<Image> images = new ArrayList<>();

    @PrePersist
    protected void onCreate() {
        if (date == null) {
            date = new Date();
        }
    }



}