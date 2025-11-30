package com.example.codebase.codebase.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;


@Entity
@Table(name="transaction_images")
@Getter
@Setter
@Builder
@NoArgsConstructor  // ✅ Thêm cái này
@AllArgsConstructor // tuỳ chọn nếu muốn
public class Image {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String url;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="transaction_id")
    private Transaction transaction;
}
