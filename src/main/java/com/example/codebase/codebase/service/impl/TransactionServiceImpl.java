package com.example.codebase.codebase.service.impl;


import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.example.codebase.codebase.dto.request.TransactionRequest;
import com.example.codebase.codebase.dto.response.ApiResponse;
import com.example.codebase.codebase.dto.response.CategoryResponse;
import com.example.codebase.codebase.dto.response.MonthCategoryResponse;
import com.example.codebase.codebase.dto.response.TransactionResponse;
import com.example.codebase.codebase.entity.*;
import com.example.codebase.codebase.exception.AppException;
import com.example.codebase.codebase.exception.ErrorCode;
import com.example.codebase.codebase.mapper.TransactionMapper;
import com.example.codebase.codebase.repository.*;
import com.example.codebase.codebase.service.TransactionService;
import org.springframework.http.HttpHeaders;
import com.example.codebase.codebase.service.WalletService;
import io.github.cdimascio.dotenv.Dotenv;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpEntity;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import org.springframework.http.HttpHeaders;

import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true, level = AccessLevel.PRIVATE)
@Slf4j
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;
    TransactionMapper mapper;
    WalletRepository walletRepository;
    CategoryRepository categoryRepository;
    GroupRepository groupRepository;
    UserRepositoty userRepository;



    @Override
    public List<TransactionResponse> getAllTransactions() {
        List<Transaction> list = transactionRepository.findAll();
        List<TransactionResponse> responses = mapToTransactionResponses(list);
        return  responses;
    }

    @Override
    public TransactionResponse getTransactionByIdFE(String idFE) {
        var transaction = transactionRepository.findByIdFE(idFE).orElseThrow(() -> new AppException(ErrorCode.TRANSACTION_NOT_EXISTED));
        TransactionResponse response = mapper.toTransactionResponse(transaction);
        response.setWalletIdFE(transaction.getWallet().getIdFE());
        response.setWalletIdFE(transaction.getCategory().getIdFE());
        response.setImage(
                transaction.getImages() == null
                        ? Collections.emptyList()
                        : transaction.getImages().stream()
                        .map(Image::getUrl)
                        .toList()
        );
        return response;
    }
    public Transaction  saveTransaction(TransactionRequest transaction, List<MultipartFile> files) {

        if (!walletRepository.existsByIdFE(transaction.getWalletIdFE())) {
            throw new AppException(ErrorCode.WALLET_NOT_EXISTED);
        }
        if (!categoryRepository.existsByIdFE(transaction.getCategoryIdFE())) {
            throw new AppException(ErrorCode.CATEGORY_NOT_EXISTED);
        }
        var transaction1 = mapper.toTransaction(transaction);
        var wallet =  walletRepository.findByIdFE(transaction.getWalletIdFE()).orElseThrow(() -> new AppException(ErrorCode.WALLET_NOT_EXISTED));
        transaction1.setWallet(wallet);
        var category =  categoryRepository.findByIdFE(transaction.getCategoryIdFE()).orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_EXISTED));
        transaction1.setCategory(category);
        transaction1.setIdFE( UUID.randomUUID().toString().replace("-", "").substring(0, 12) );
        List<String> urls = null;

        if (files != null && !files.isEmpty()) {
            urls = upAndGetImageCloud(files);

            // Tạo entity ảnh
            List<Image> images = urls.stream()
                    .map(url -> Image.builder()
                            .url(url)
                            .transaction(transaction1)
                            .build())
                    .toList();
            transaction1.setImages(images);
        }
        else {
            transaction1.setImages(new ArrayList<>()); // khởi tạo list rỗng
        }

      Transaction transaction2 =   transactionRepository.save(transaction1);
        return  transaction2;
    }
    @Override
    public TransactionResponse createTransaction(TransactionRequest transaction, List<MultipartFile> files ) {

        if (transactionRepository.existsByIdFE(transaction.getIdFE())) {
            throw new AppException(ErrorCode.TRANSACTION_EXISTED);
        }
//        if (!walletRepository.existsByIdFE(transaction.getWalletIdFE())) {
//            throw new AppException(ErrorCode.WALLET_NOT_EXISTED);
//        }
//        if (!categoryRepository.existsByIdFE(transaction.getCategoryIdFE())) {
//            throw new AppException(ErrorCode.CATEGORY_NOT_EXISTED);
//        }
//        var transaction1 = mapper.toTransaction(transaction);
//        var wallet =  walletRepository.findByIdFE(transaction.getWalletIdFE()).orElseThrow(() -> new AppException(ErrorCode.WALLET_NOT_EXISTED));
//        transaction1.setWallet(wallet);
//        var category =  categoryRepository.findByIdFE(transaction.getCategoryIdFE()).orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_EXISTED));
//        transaction1.setCategory(category);
//        transaction1.setIdFE( UUID.randomUUID().toString().replace("-", "").substring(0, 12) );
//        List<String> urls = null;
//
//        if (files != null && !files.isEmpty()) {
//            urls = upAndGetImageCloud(files);
//
//            // Tạo entity ảnh
//            List<Image> images = urls.stream()
//                    .map(url -> Image.builder()
//                            .url(url)
//                            .transaction(transaction1)
//                            .build())
//                    .toList();
//            transaction1.setImages(images);
//        }
//        else {
//            transaction1.setImages(new ArrayList<>()); // khởi tạo list rỗng
//        }
//
//
//
//        transactionRepository.save(transaction1);
        var transaction1 = saveTransaction(transaction, files);
        var newTransaction = transactionRepository.findByIdFE(transaction1.getIdFE()).orElseThrow(() -> new AppException(ErrorCode.WALLET_NOT_EXISTED));
        TransactionResponse response = mapper.toTransactionResponse(newTransaction);
        response.setWalletIdFE(newTransaction.getWallet().getIdFE());
        response.setCategoryIdFE(newTransaction.getCategory().getIdFE());
        // Lấy URL ảnh về response (tuỳ bạn có muốn)
        response.setImage(
                newTransaction.getImages() == null
                        ? Collections.emptyList()
                        : newTransaction.getImages().stream()
                        .map(Image::getUrl)
                        .toList()
        );
        return response;
    }

    @Override
    public TransactionResponse updateTransaction(TransactionRequest transaction, List<MultipartFile> files) {

        if (!transactionRepository.existsByIdFE(transaction.getIdFE())) {
            throw new AppException(ErrorCode.TRANSACTION_NOT_EXISTED);
        }

        if (!walletRepository.existsByIdFE(transaction.getWalletIdFE())) {
            throw new AppException(ErrorCode.WALLET_NOT_EXISTED);
        }
        if (!categoryRepository.existsByIdFE(transaction.getCategoryIdFE())) {
            throw new AppException(ErrorCode.CATEGORY_NOT_EXISTED);
        }


//        existingTransaction.setAmount(transaction.getAmount());
//          existingTransaction.setDate(transaction.getDate());
//          existingTransaction.setNote(transaction.getNote());
////          existingTransaction.setImage(transaction.getImage());
//        var wallet =  walletRepository.findByIdFE(transaction.getWalletIdFE()).orElseThrow(() -> new AppException(ErrorCode.WALLET_NOT_EXISTED));
//        existingTransaction.setWallet(wallet);
//        var category =  categoryRepository.findByIdFE(transaction.getCategoryIdFE()).orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_EXISTED));
//        existingTransaction.setCategory(category);

        Transaction newTransaction = saveTransaction(transaction, files);
        TransactionResponse response = mapper.toTransactionResponse(newTransaction);
        response.setWalletIdFE(newTransaction.getWallet().getIdFE());
        response.setCategoryIdFE(newTransaction.getCategory().getIdFE());
        response.setImage(
                newTransaction.getImages() == null
                        ? Collections.emptyList()
                        : newTransaction.getImages().stream()
                        .map(Image::getUrl)
                        .toList()
        );
        return response;

    }

    @Override
    public String deleteTransaction(String idFE) {
        var group = transactionRepository.findByIdFE(idFE).orElseThrow(() -> new AppException(ErrorCode.TRANSACTION_NOT_EXISTED));
        transactionRepository.delete(group);
        return "Delete successfully";
    }

    public List<TransactionResponse> mapToTransactionResponses(List<Transaction> transactions) {
        List<TransactionResponse> responses = transactions.stream().map(
                transaction -> {
                    TransactionResponse dto = mapper.toTransactionResponse(transaction);
                    dto.setWalletIdFE(transaction.getWallet().getIdFE());
                    dto.setCategoryIdFE(transaction.getCategory().getIdFE());
                    return dto;
                }
        ).toList();
        return responses;
    }

//
    public List<Transaction> getTransactionByWallet(String walletIdFE){
        var wallet =  walletRepository.findByIdFE(walletIdFE).orElseThrow(() -> new AppException(ErrorCode.WALLET_NOT_EXISTED));
        List<Transaction> list = transactionRepository.findByWallet(wallet);
        return  list;

    }

    public List<Transaction> getTransactionByWalletAndCategoryGroup(Integer walletId, String groupName){
        List<Transaction> list = transactionRepository.findByWalletAndCategoryGroup(walletId, groupName);
        return  list;

    }

    public Double calculateTotalAmount(List<Transaction> transactions){
        Double total = 0.0;
        total = transactions.stream()
                .map(Transaction::getAmount)
                .reduce(0.0, Double::sum);
        return total;
    }

    public  List<String> upAndGetImageCloud(List<MultipartFile> files) {
        List<String> uploadedUrls;
        try {
            Dotenv dotenv = Dotenv.load();
            Cloudinary cloudinary = new Cloudinary(dotenv.get("CLOUDINARY_URL"));

            uploadedUrls = new ArrayList<>();

            // 1) Upload từng file lên Cloudinary và thu secure_url
            for (MultipartFile file : files) {
                Map uploadParams = ObjectUtils.asMap(
                        "use_filename", true,
                        "unique_filename", false,
                        "overwrite", true
                );

                Map uploadResult = cloudinary.uploader().upload(file.getBytes(), uploadParams);
                String publicId = (String) uploadResult.get("public_id");

                Map resource = cloudinary.api().resource(publicId, ObjectUtils.asMap("quality_analysis", true));
                String secureUrl = (String) resource.get("secure_url");
                uploadedUrls.add(secureUrl);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return uploadedUrls;
    }

    public Map<String, Object> callAI ( List<String> uploadedUrls ){
        // 2) Gửi danh sách URLs đến classify API (API trả về 1 object tổng hợp)
        String apiUrl = "https://malisa-unretinued-shonta.ngrok-free.dev/classify_invoice";
        RestTemplate rest = new RestTemplate();

        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("urls", uploadedUrls);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> requestEntity = new HttpEntity<>(requestBody, headers);

        ResponseEntity<Map> classifyResponse = rest.postForEntity(apiUrl, requestEntity, Map.class);

        if (!classifyResponse.getStatusCode().is2xxSuccessful()) {
            throw new RuntimeException("Classify API returned non-2xx: " + classifyResponse.getStatusCode());
        }

        Map<String, Object> classifyResult = classifyResponse.getBody();
        if (classifyResult == null) classifyResult = new HashMap<>();

        return classifyResult;

    }

//     lấy theo wallet
    @Override
    public List<TransactionResponse> getTransactionsByWalletIdFE(String walletIdFE) {
        List<Transaction> list = getTransactionByWallet(walletIdFE);
        List<TransactionResponse> responses = list.stream().map(
                transaction -> {
                    TransactionResponse response = mapper.toTransactionResponse(transaction);
                    response.setWalletIdFE(walletIdFE);
                    return response;
                    }).toList();
        return  responses;
    }


// tổng tiền theo wallet
    @Override
    public Double getTotalAmontByWalletIdFE(String walletIdFE) {
        Double total = 0.0;
        Wallet wallet = walletRepository.findByIdFE(walletIdFE).orElseThrow(() -> new AppException(ErrorCode.WALLET_NOT_EXISTED));
//        List<Transaction> transactions = transactionRepository.findByWalletAndCategoryGroup(wallet.getId(), "Income");
        List<Transaction> transactionsIncome = getTransactionByWalletAndCategoryGroup(wallet.getId(), "Income");

        Double income = calculateTotalAmount(transactionsIncome);
        List<Transaction> transactionsExpense = getTransactionByWalletAndCategoryGroup(wallet.getId(), "Expense");
        Double expense = calculateTotalAmount(transactionsExpense);
        total = income - expense;
        return total;
    }
//  lấy theo group
    @Override
    public List<TransactionResponse> getTransactionsByGroupIdFE(TransactionRequest request) {
        Wallet wallet = walletRepository.findByIdFE(request.getWalletIdFE()).orElseThrow(() -> new AppException(ErrorCode.WALLET_NOT_EXISTED));
        List<Transaction> list =getTransactionByWalletAndCategoryGroup(wallet.getId(), request.getGroupName());

        return List.of();
    }
// lấy tổng tiền theo group
    @Override
    public Double getTotalAmountByGroupIdFE(TransactionRequest request) {
        Wallet wallet = walletRepository.findByIdFE(request.getWalletIdFE()).orElseThrow(() -> new AppException(ErrorCode.WALLET_NOT_EXISTED));
        List<Transaction> list =getTransactionByWalletAndCategoryGroup(wallet.getId(), request.getGroupName());
        Double totalAmount = calculateTotalAmount(list);
        return totalAmount;
    }

    @Override
    public List<TransactionResponse> getTransactionsByCategoryIdFE(TransactionRequest request) {

        Wallet wallet = walletRepository.findByIdFE(request.getWalletIdFE()).orElseThrow(() -> new AppException(ErrorCode.WALLET_NOT_EXISTED));
        Category category = categoryRepository.findByIdFE(request.getCategoryIdFE()).orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_EXISTED));

//        List<>


        return List.of();
    }

    @Override
    public Double getTotalAmountByCategoryIdFE(TransactionRequest request) {
        return 0.0;
    }

    @Override
    public List<TransactionResponse> getTransactionsByDateRange(Date startDate, Date endDate) {
        return List.of();
    }

    @Override
    public Double getTotalAmountByDateRange(Date startDate, Date endDate) {
        return 0.0;
    }

    @Override
    public List<TransactionResponse> getTransactionsBySpecificDate(Date date) {
        return List.of();
    }

    @Override
    public Double getTotalAmountBySpecificDate(Date date) {
        return 0.0;
    }

//    @Override
//    public List<TransactionResponse> getTransactionsBySpecificMonth(int month, int year) {
//        return List.of();
//    }

//
//    @Override
//    public Double getTotalAmountBySpecificMonth(int month, int year) {
//        return 0.0;
//    }

    @Override
    public List<TransactionResponse> getTransactionsBySpecificYear(int year) {
        return List.of();
    }

    @Override
    public Double getTotalAmountBySpecificYear(int year) {
        return 0.0;
    }


    public Map<String, Object> testUpload (List<MultipartFile> files) {

        try {
            List<String> uploadedUrls = upAndGetImageCloud(files);

            Map<String, Object> classifyResult = callAI(uploadedUrls);
            // 3) Lấy invoice_type và total_amount (raw)
            Object invoiceTypeObj = classifyResult.get("invoice_type");
            Object totalAmountObj = classifyResult.get("total_amount");

            String invoiceType = invoiceTypeObj != null ? invoiceTypeObj.toString() : null;
            String totalAmountRaw = totalAmountObj != null ? totalAmountObj.toString() : null;

            // 4) Nếu muốn, parse total_amount từ chuỗi dạng "2.816.915" sang long (2816915)
            Long parsedTotal = null;
            if (totalAmountRaw != null && !totalAmountRaw.isBlank()) {
                // loại bỏ tất cả ký tự không phải số (ví dụ dấu chấm, dấu phẩy, khoảng trắng, ký tự tiền tệ)
                String digitsOnly = totalAmountRaw.replaceAll("[^0-9]", "");
                if (!digitsOnly.isBlank()) {
                    try {
                        parsedTotal = Long.parseLong(digitsOnly);
                    } catch (NumberFormatException ex) {
                        // không parse được — giữ parsedTotal = null
                    }
                }
            }

            // 5) Chuẩn bị response
            Map<String, Object> finalResult = new HashMap<>();
            finalResult.put("image_urls", uploadedUrls);       // danh sách url đã upload
            finalResult.put("invoice_type", invoiceType);      // string trả về từ API
            finalResult.put("total_amount", totalAmountRaw);   // raw string
            finalResult.put("total_amount_parsed", parsedTotal); // số nguyên (nếu parse được, else null)

            return finalResult;

        } catch (Exception e) {
            throw new RuntimeException("Error uploading or classifying images", e);
        }

    }
    @Override
    public List<TransactionResponse> getTransactionByUIdFE(String uidFE){
        User user = userRepository.findByIdFE(uidFE).orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));
        List<Transaction> transactions = transactionRepository.findByUserId(uidFE);
        List<TransactionResponse> list = mapToTransactionResponses(transactions);
        return list;
    }

    public Double getTotalAmountByUIdFE(String uidFE) {
        User user = userRepository.findByIdFE(uidFE).orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));
        List<Transaction> transactions = transactionRepository.findByUserId(uidFE);
        Double total = calculateTotalAmount(transactions);
        return total;

    }

//    public List<Transaction> getTransactionsBySpecificMonth(String groupName, int month, int year) {
//        List<Transaction> list = transactionRepository.findByGroupAndMonth(groupName, month, year);
//        return list;
//    }

    public Double getTotalAmountBySpecificMonth(String uiDFE, String groupName, int month, int year) {
        Double total = transactionRepository.sumAmountByGroupAndMonth( uiDFE, groupName, month, year);
        return total;
    }
    @Override
    public List<MonthCategoryResponse> getTotalAmountBySpecificMonthCategory(String uIdFE, String groupName, int month, int year) {
        List<Object[]> list  = transactionRepository.getTotalAmountByCategoryNative(  uIdFE, groupName, month, year);
        List<MonthCategoryResponse> dtoList = list.stream()
                .map(r -> new MonthCategoryResponse((String) r[0], (Double) r[1]))
                .collect(Collectors.toList());
        return dtoList;

    }
}

