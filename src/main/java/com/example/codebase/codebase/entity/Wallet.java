package com.example.codebase.codebase.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Entity
@Table(name = "wallets")
@Data
@Builder
@NoArgsConstructor   // bắt buộc cho JPA
@AllArgsConstructor  // tiện khi cần tạo object đầy đủ
public class Wallet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "id_FE", length = 255)
    private String idFE;

    @Column(name = "wallet_name", length = 255)
    private String walletName;

    @ManyToOne
    @JoinColumn(name = "user_id")   // khóa ngoại
    private User user;
}
