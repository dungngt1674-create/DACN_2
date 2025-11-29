package com.example.codebase.codebase.service;

import com.example.codebase.codebase.entity.Transaction;
import com.example.codebase.codebase.entity.User;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.util.List;

public interface AiService {

//    public
    public String messageAi(String message);
    public ByteArrayInputStream exportTransactionsToExcel(List<Transaction> transactions, User user);





}
