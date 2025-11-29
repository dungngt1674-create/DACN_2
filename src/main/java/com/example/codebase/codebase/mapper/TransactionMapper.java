package com.example.codebase.codebase.mapper;

import com.example.codebase.codebase.dto.request.CategoryRequest;
import com.example.codebase.codebase.dto.request.TransactionRequest;
import com.example.codebase.codebase.dto.response.CategoryResponse;
import com.example.codebase.codebase.dto.response.TransactionResponse;
import com.example.codebase.codebase.entity.Category;
import com.example.codebase.codebase.entity.Transaction;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;


@Mapper(componentModel = "spring")
public interface TransactionMapper {
    @Mapping(target = "wallet", ignore = true)
    @Mapping(target = "category", ignore = true)
    Transaction toTransaction(TransactionRequest requestDTO);

    // Map từ Entity sang ResponseDTO
    TransactionResponse toTransactionResponse(Transaction transaction);
}
