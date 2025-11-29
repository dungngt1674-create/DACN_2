package com.example.codebase.codebase.service;

import com.example.codebase.codebase.dto.request.WalletRequest;
import com.example.codebase.codebase.dto.response.WalletResponse;
import com.example.codebase.codebase.entity.Wallet;
import org.springframework.stereotype.Service;

import java.util.List;

public interface WalletService {

    // Lấy tất cả wallet
    List<WalletResponse> getAllWallets();

    // Lấy wallet theo id
    WalletResponse getWalletByIdFe(String idFE);

    // Tạo mới wallet
    WalletResponse createWallet(WalletRequest wallet);

    // Cập nhật wallet
    WalletResponse updateWallet(String idFE, WalletRequest wallet);

    // Xóa wallet
    String deleteWallet(String idFE);
//    gọi wallet theo user idFE
    List<WalletResponse> getWalletsByUserIdFE(String uidfe);
}
