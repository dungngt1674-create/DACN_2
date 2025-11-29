package com.example.codebase.codebase.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class WalletRequest {
    String idFE;
    @JsonProperty("uidFE")
    String uIdFE;
    String walletName;
}
