package com.example.codebase.codebase.service.impl;

import com.example.codebase.codebase.dto.request.WalletRequest;
import com.example.codebase.codebase.dto.response.WalletResponse;
import com.example.codebase.codebase.entity.Role;
import com.example.codebase.codebase.entity.User;
import com.example.codebase.codebase.entity.Wallet;
import com.example.codebase.codebase.exception.AppException;
import com.example.codebase.codebase.exception.ErrorCode;
import com.example.codebase.codebase.mapper.UserMapper;
import com.example.codebase.codebase.mapper.WalletMapper;
import com.example.codebase.codebase.repository.UserRepositoty;
import com.example.codebase.codebase.repository.WalletRepository;
import com.example.codebase.codebase.service.WalletService;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.HashSet;
import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true, level = lombok.AccessLevel.PRIVATE)
public class WalletServiceImpl implements WalletService {

    WalletRepository walletRepository;
    WalletMapper mapper;
    UserRepositoty userRepositoty;
    @PreAuthorize("hasRole('USER')")
    @Override
    public List<WalletResponse> getAllWallets() {

       List<Wallet> list = walletRepository.findAll();
       List<WalletResponse> responses = list.stream()
               .map(wallet -> {
                     WalletResponse dto = mapper.toWalletResponse(wallet);
                        dto.setUidFE(wallet.getUser().getIdFE());
                     return dto;
               })
               .toList();
        return responses;
    }

    @Override
    public WalletResponse getWalletByIdFe(String idFE) {
        var wallet =  walletRepository.findByIdFE(idFE).orElseThrow(() ->new AppException(ErrorCode.WALLET_NOT_EXISTED));
        WalletResponse response = mapper.toWalletResponse(wallet);
        response.setUidFE(wallet.getUser().getIdFE());
        return response;
    }

    @Override
    public WalletResponse createWallet(WalletRequest wallet) {

        User user = userRepositoty.findByIdFE(wallet.getUIdFE())
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));
        List<Wallet> wallets = walletRepository.findByUserIdFE(user.getIdFE());
        boolean existed = wallets.stream()
                .anyMatch(w -> w.getWalletName().equalsIgnoreCase(wallet.getWalletName()));

        if (existed) {
            throw new AppException(ErrorCode.WALLET_EXISTED);
        }

        var wallet1 = mapper.toWallet(wallet);


        wallet1.setIdFE(wallet1.getWalletName() + new Date().toString() );
        wallet1.setUser(user);
        walletRepository.save(wallet1);

        var newWallet = walletRepository.findByIdFE(wallet1.getIdFE()).orElseThrow(() -> new AppException(ErrorCode.WALLET_NOT_EXISTED));
        WalletResponse response = mapper.toWalletResponse(newWallet);
        return response;
    }

    @Override
    public WalletResponse updateWallet(String idFE, WalletRequest wallet) {
        var existingWallet = walletRepository.findByIdFE(idFE)
                .orElseThrow(() -> new AppException(ErrorCode.WALLET_NOT_EXISTED));
        existingWallet.setWalletName(wallet.getWalletName());
        WalletResponse response = mapper.toWalletResponse(walletRepository.save(existingWallet));
        response.setUidFE(existingWallet.getUser().getIdFE());
        return response;

    }

    @Override
    public String deleteWallet(String idFE) {
        var wallet = walletRepository.findByIdFE(idFE).orElseThrow(() -> new AppException(ErrorCode.WALLET_NOT_EXISTED));
        walletRepository.delete(wallet);
        return "Delete successfully";
    }

    @Override
    public List<WalletResponse> getWalletsByUserIdFE(String request) {

        User user = userRepositoty.findByIdFE(request)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));

        List<Wallet> list = walletRepository.findByUser(user);
        List<WalletResponse> responses = list.stream().map(
                wallet -> {
                    WalletResponse dto = mapper.toWalletResponse(wallet);
                    dto.setUidFE(user.getIdFE());
                    return dto;

                } ).toList();
        return responses;

    }


}