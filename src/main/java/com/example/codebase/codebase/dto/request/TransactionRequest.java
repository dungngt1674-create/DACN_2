package com.example.codebase.codebase.dto.request;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.Date;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TransactionRequest {
    String idFE;
    String categoryIdFE;
    String walletIdFE;
    double amount;
    Date date;
    String note;
    String image;
    String groupName;
}
