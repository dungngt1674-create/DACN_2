package com.example.codebase.codebase.controller;

import com.example.codebase.codebase.dto.request.CategoryRequest;
import com.example.codebase.codebase.dto.request.TransactionRequest;
import com.example.codebase.codebase.dto.response.ApiResponse;
import com.example.codebase.codebase.dto.response.CategoryResponse;
import com.example.codebase.codebase.dto.response.TransactionResponse;
import com.example.codebase.codebase.service.CategoryService;
import com.example.codebase.codebase.service.TransactionService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("api/v1/transactions")
@RequiredArgsConstructor
@Slf4j
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class TransactionController {

    private TransactionService service;

    @GetMapping("")
    public ApiResponse<List<TransactionResponse>> getAllGroups() {
        List<TransactionResponse> list = service.getAllTransactions();
        ApiResponse<List<TransactionResponse>> response = new ApiResponse<>();
        response.setResult(list);
        return response;
    }

    @PostMapping("")
    public ApiResponse<TransactionResponse> createGroup(@RequestBody TransactionRequest request) {
        TransactionResponse wallet = service.createTransaction(request);
        ApiResponse<TransactionResponse> response = new ApiResponse<>();
        response.setResult(wallet);
        return response;
    }

    @GetMapping("{idFE}")
    public ApiResponse<TransactionResponse> getTranSactionByIdFE(@PathVariable String idFE) {
        TransactionResponse wallet = service.getTransactionByIdFE(idFE);
        ApiResponse<TransactionResponse> response = ApiResponse.<TransactionResponse>builder().result(wallet).build();
        return response;
    }
    @PutMapping("{idFE}")
    public ApiResponse<TransactionResponse> updateTransaction(@PathVariable String idFE, @RequestBody TransactionRequest request) {
        TransactionResponse wallet = service.updateTransaction(idFE, request);
        ApiResponse<TransactionResponse> response = new ApiResponse<>();
        response.setResult(wallet);
        return response;

    }
    @DeleteMapping("{idFE}")
    public  ApiResponse<String> deleteGroup(@PathVariable String idFE) {
        String response = service.deleteTransaction(idFE);
        return ApiResponse.<String>builder().message(response).build();
    }
    @GetMapping("wallet/{walletIdFE}")
    public ApiResponse<List<TransactionResponse>> getTransactionsByWalletIdFE(@PathVariable String walletIdFE) {
        List<TransactionResponse> list = service.getTransactionsByWalletIdFE(walletIdFE);
        ApiResponse<List<TransactionResponse>> response = new ApiResponse<>();
        response.setResult(list);
        return response;
    }
//    getTotalAmontByWalletIdFE
//    getTransactionsByWalletIdFE
    @GetMapping("amount/{walletIdFE}")
    public ApiResponse<Double> getTotalAmontByWalletIdFE(@PathVariable String walletIdFE) {
        Double total = service.getTotalAmontByWalletIdFE(walletIdFE);
        ApiResponse<Double> response = new ApiResponse<>();
        response.setResult(total);
        return response;
    }



    @PostMapping(value = "test-upload-multiple", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ApiResponse<Map<String, Object>> uploadMultiple(
            @RequestParam("files") List<MultipartFile> files
    ) {
        ApiResponse<Map<String, Object>> response = new ApiResponse<>();
        try {
            Map<String, Object> result = service.testUpload(files);
            response.setResult(result);
            response.setMessage("Success");
        } catch (Exception e) {
            response.setMessage("Upload or classify failed: " + e.getMessage());
        }
        return response;
    }

//    getTransactionByUIdFE
    @GetMapping("user/{uidFE}")
    public ApiResponse<List<TransactionResponse>> getTransactionByUIdFE(@PathVariable String uidFE) {
        List<TransactionResponse> list = service.getTransactionByUIdFE(uidFE);
        ApiResponse<List<TransactionResponse>> response = new ApiResponse<>();
        response.setResult(list);
        return response;
    }
}
