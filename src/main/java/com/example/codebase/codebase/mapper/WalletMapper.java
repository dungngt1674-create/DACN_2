package com.example.codebase.codebase.mapper;

import com.example.codebase.codebase.dto.request.UserRequest;
import com.example.codebase.codebase.dto.request.WalletRequest;
import com.example.codebase.codebase.dto.response.UserResponse;
import com.example.codebase.codebase.dto.response.WalletResponse;
import com.example.codebase.codebase.entity.User;
import com.example.codebase.codebase.entity.Wallet;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface WalletMapper {
    @Mapping(target = "id", ignore = true)
    Wallet toWallet(WalletRequest request);

    @Mapping(target = "uidFE",ignore = true)
    WalletResponse toWalletResponse(Wallet wallet);
}
