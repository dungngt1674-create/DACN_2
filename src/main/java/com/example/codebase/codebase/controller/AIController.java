package com.example.codebase.codebase.controller;

import com.cloudinary.Api;
import com.example.codebase.codebase.dto.response.ApiResponse;
import com.example.codebase.codebase.entity.Transaction;
import com.example.codebase.codebase.entity.User;
import com.example.codebase.codebase.repository.TransactionRepository;
import com.example.codebase.codebase.repository.UserRepositoty;
import com.example.codebase.codebase.service.AiService;
import com.example.codebase.codebase.service.UserService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayInputStream;
import java.util.List;

@RestController
@RequestMapping("api/v1/ai")
@RequiredArgsConstructor
@Slf4j
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AIController {

    TransactionRepository transactionRepository;
    AiService aiService;
    UserRepositoty userRepositoty;
//    @PostMapping("/message")
//    public ApiResponse<String> sendMessageToAI() {
//        String aiResponse = "This is a placeholder response from the AI service.";
////        String
//        return ApiResponse.<String>builder().result(aiResponse).build();
//    }

    @GetMapping("/export/{userIdFE}")
    public ResponseEntity<InputStreamResource> exportTransactions(@PathVariable String userIdFE)  {
//        return ApiResponse.<String>builder().result("Export functionality is currently disabled.").build();
// ResponseEntity<InputStreamResource>
        User user =  userRepositoty.findByIdFE(userIdFE).orElseThrow(() -> new RuntimeException("User not found"));
        List<Transaction> list = transactionRepository.findTransactionsByUserId(user.getIdFE());
        ByteArrayInputStream excel = aiService.exportTransactionsToExcel(list, user);

        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Disposition", "attachment; filename=transactions.xlsx");

        return ResponseEntity.ok()
                .headers(headers)
                .contentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .body(new InputStreamResource(excel));

    }

}
