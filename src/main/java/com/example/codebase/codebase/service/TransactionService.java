package com.example.codebase.codebase.service;

import com.example.codebase.codebase.dto.request.TransactionRequest;
import com.example.codebase.codebase.dto.response.MonthCategoryResponse;
import com.example.codebase.codebase.dto.response.TransactionResponse;
import com.example.codebase.codebase.entity.Transaction;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface TransactionService {

    // Lấy tất cả transaction
    List<TransactionResponse> getAllTransactions();

    // Lấy transaction theo id
    TransactionResponse getTransactionByIdFE(String idFE);

    // Tạo mới transaction
     TransactionResponse createTransaction(TransactionRequest transaction, List<MultipartFile> files );

    // Cập nhật transaction
    TransactionResponse updateTransaction(TransactionRequest transaction, List<MultipartFile> files );

    // Xóa transaction
    String deleteTransaction(String id);
//    Lấy transaction theo wallet idFE
    List<TransactionResponse> getTransactionsByWalletIdFE(String walletIdFE);
//     Lấy tổng amount theo wallet idFE
    Double getTotalAmontByWalletIdFE(String walletIdFE);
//    Lấy transaction theo Group
    List<TransactionResponse> getTransactionsByGroupIdFE(TransactionRequest request);
//  Lấy tổng amount theo Group
    Double getTotalAmountByGroupIdFE(TransactionRequest request);
//   Lấy transaction theo Category
    List<TransactionResponse> getTransactionsByCategoryIdFE(TransactionRequest request);
//   Lấy tổng amount theo Category
    Double getTotalAmountByCategoryIdFE(TransactionRequest request);
//    Lấy transaction theo khoảng thời gian
    List<TransactionResponse> getTransactionsByDateRange(Date startDate, Date endDate);
//    Lấy tổng amount theo khoảng thời gian
    Double getTotalAmountByDateRange(Date startDate, Date endDate);
//    Lấy transaction theo ngày cụ  thể
    List<TransactionResponse> getTransactionsBySpecificDate(Date date);
//    Lấy tổng amount theo ngày cụ thể
    Double getTotalAmountBySpecificDate(Date date);
//    Lấy transaction theo tháng cụ thể
//    List<Transaction> getTransactionsBySpecificMonth(String groupName,int month, int year);
//    Lấy tổng amount theo tháng cụ thể
    Double getTotalAmountBySpecificMonth(String uIdFE,String groupName, int month, int year);
//    Lấy transaction theo năm cụ thể
    List<TransactionResponse> getTransactionsBySpecificYear(int year);
//    Lấy tổng amount theo năm cụ thể
    Double getTotalAmountBySpecificYear(int year);
//   upload image test
    public Map<String, Object> testUpload (List<MultipartFile> files);
// getTransactionByUIdFE
    public List<TransactionResponse> getTransactionByUIdFE(String uidfe);
// upload image cloud
  public  List<String> upAndGetImageCloud(List<MultipartFile> files);
  public List<MonthCategoryResponse> getTotalAmountBySpecificMonthCategory(String uIdFE, String groupName, int month, int year);
}
