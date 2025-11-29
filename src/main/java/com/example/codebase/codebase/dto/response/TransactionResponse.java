package com.example.codebase.codebase.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.Date;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TransactionResponse {
    String idFE;
    double amount;
    Date date;
    String note;
    String image;

    String categoryIdFE;
//    String categoryName;
//    String categoryIdFE;

    String walletIdFE;
//    String walletName;
//    String walletIdFE;
}
