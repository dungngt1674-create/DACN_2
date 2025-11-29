package com.example.codebase.codebase.controller;

import com.example.codebase.codebase.dto.request.WalletRequest;
import com.example.codebase.codebase.dto.response.ApiResponse;
import com.example.codebase.codebase.dto.response.WalletResponse;
import com.example.codebase.codebase.service.WalletService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/wallets")
@RequiredArgsConstructor
@Slf4j
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class WalletController {

    private WalletService service;

    @GetMapping("")
    public ApiResponse<List<WalletResponse>> getAllWallets() {
        List<WalletResponse> list = service.getAllWallets();
        ApiResponse<List<WalletResponse>> response = new ApiResponse<>();
        response.setResult(list);
        return response;
    }

    @PostMapping("")
    public ApiResponse<WalletResponse> createWallet(@RequestBody WalletRequest request) {
        WalletResponse wallet = service.createWallet(request);
        ApiResponse<WalletResponse> response = new ApiResponse<>();
        response.setResult(wallet);
        return response;
    }

    @GetMapping("{idFE}")
    public ApiResponse<WalletResponse> getWalletByIdFE(@PathVariable String idFE) {
        WalletResponse wallet = service.getWalletByIdFe(idFE);
        ApiResponse<WalletResponse> response = ApiResponse.<WalletResponse>builder().result(wallet).build();
        return response;
    }
    @PutMapping("{idFE}")
    public ApiResponse<WalletResponse> updateWallet(@PathVariable String idFE, @RequestBody WalletRequest request) {
        WalletResponse wallet = service.updateWallet(idFE, request);
        ApiResponse<WalletResponse> response = new ApiResponse<>();
        response.setResult(wallet);
        return response;

    }
    @DeleteMapping("{idFE}")
    public  ApiResponse<String> deleteWaletlet(@PathVariable String idFE) {
        String response = service.deleteWallet(idFE);
        return ApiResponse.<String>builder().
                message(response).build();
    }

    @GetMapping("/user/{udife}")
    public ApiResponse<List<WalletResponse>> getWalletsByUserIdFE(@PathVariable String  udife) {
        List<WalletResponse> list = service.getWalletsByUserIdFE(udife);
        ApiResponse<List<WalletResponse>> response = new ApiResponse<>();
        response.setResult(list);
        return response;
    }

}
