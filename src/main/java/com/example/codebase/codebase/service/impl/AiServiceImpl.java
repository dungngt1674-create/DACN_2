package com.example.codebase.codebase.service.impl;

import com.example.codebase.codebase.entity.Transaction;
import com.example.codebase.codebase.entity.User;
import com.example.codebase.codebase.exception.AppException;
import com.example.codebase.codebase.exception.ErrorCode;
import com.example.codebase.codebase.service.AiService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true, level = lombok.AccessLevel.PRIVATE)

public class AiServiceImpl implements AiService {
    @Override
    public String messageAi(String message) {
        // 2) Gửi danh sách URLs đến classify API (API trả về 1 object tổng hợp)
        String apiUrl = "https://malisa-unretinued-shonta.ngrok-free.dev/classify_invoice";
        RestTemplate rest = new RestTemplate();

        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("message", message);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> requestEntity = new HttpEntity<>(requestBody, headers);

        ResponseEntity<Map> classifyResponse = rest.postForEntity(apiUrl, requestEntity, Map.class);

        if (!classifyResponse.getStatusCode().is2xxSuccessful()) {
            throw new RuntimeException("Classify API returned non-2xx: " + classifyResponse.getStatusCode());
        }

        Map<String, Object> classifyResult = classifyResponse.getBody();
        if (classifyResult == null) classifyResult = new HashMap<>();
        Object messageObj = classifyResult.get("message");
        String messageType = messageObj != null ? messageObj.toString() : null;
        return messageType;
    }


    public ByteArrayInputStream exportTransactionsToExcel(List<Transaction> transactions, User user)  {
        XSSFWorkbook workbook = new XSSFWorkbook();
        XSSFSheet sheet = workbook.createSheet("Transactions");

        // Header
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("UserName");
        header.createCell(1).setCellValue("Amount");
        header.createCell(2).setCellValue("Wallet");
        header.createCell(3).setCellValue("Category");
        header.createCell(4).setCellValue("Group");
        header.createCell(5).setCellValue("Note");
        header.createCell(6).setCellValue("Date");

        // Body
        int rowIdx = 1;
        for (Transaction t : transactions) {
            Row row = sheet.createRow(rowIdx++);
            row.createCell(0).setCellValue(user.getUsername());
            row.createCell(1).setCellValue(t.getAmount());
            row.createCell(2).setCellValue(t.getWallet().getWalletName());
            row.createCell(3).setCellValue(t.getCategory().getCategoryname());
            row.createCell(4).setCellValue(t.getCategory().getGroup().getGroupName());
            row.createCell(5).setCellValue(t.getNote());
            row.createCell(6).setCellValue(t.getDate().toString());
        }

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        try {
            workbook.write(out);
            workbook.close();
        } catch (IOException e) {
            throw new AppException(ErrorCode.EXCEL_ERROR);
        }

        return new ByteArrayInputStream(out.toByteArray());
    }

    public void sendExcelToExternalAPI(ByteArrayInputStream excelStream) {
        // Chuyển InputStream → ByteArrayResource
        byte[] bytes = excelStream.readAllBytes();
        ByteArrayResource fileAsResource = new ByteArrayResource(bytes) {
            @Override
            public String getFilename() {
                return "transactions.xlsx";
            }
        };

        // Tạo body multipart
        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        body.add("file", fileAsResource);

        // Header
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);

        HttpEntity<MultiValueMap<String, Object>> requestEntity =
                new HttpEntity<>(body, headers);

        RestTemplate restTemplate = new RestTemplate();

        String url = "https://operably-wineless-adena.ngrok-free.dev/upload_csv";

        ResponseEntity<String> response =
                restTemplate.postForEntity(url, requestEntity, String.class);

        System.out.println("Upload response: " + response.getBody());

    }

    public String exportAndSendTransactions(List<Transaction> transactions, User user) {
        // 1. Xuất Excel ra ByteArrayInputStream
        ByteArrayInputStream excelStream = exportTransactionsToExcel(transactions, user);
        try {
            // 2. Chuyển InputStream → ByteArrayResource
            byte[] bytes = excelStream.readAllBytes();
            ByteArrayResource fileAsResource = new ByteArrayResource(bytes) {
                @Override
                public String getFilename() {
                    return "transactions.xlsx";
                }
            };

            // 3. Tạo body multipart
            MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
            body.add("file", fileAsResource);

            // 4. Header
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.MULTIPART_FORM_DATA);

            HttpEntity<MultiValueMap<String, Object>> requestEntity =
                    new HttpEntity<>(body, headers);

            // 5. Gửi request
            RestTemplate restTemplate = new RestTemplate();
            String url = "https://operably-wineless-adena.ngrok-free.dev/upload_csv";

            ResponseEntity<String> response =
                    restTemplate.postForEntity(url, requestEntity, String.class);

            // 6. Đọc response JSON
            String responseBody = response.getBody();
            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(responseBody);

            // 7. Lấy message từ JSON
            String message = root.path("message").asText();

            return message;

        } catch (IOException e) {
            throw new AppException(ErrorCode.EXCEL_ERROR);
        }
    }


    public String exportAndSendTransactionsTest(List<Transaction> transactions, User user) {

        // 1. Xuất Excel ra ByteArrayInputStream
        ByteArrayInputStream excelStream = exportTransactionsToExcel(transactions, user);


            // 2. Chuyển InputStream → ByteArrayResource
            byte[] bytes = excelStream.readAllBytes();
            ByteArrayResource fileAsResource = new ByteArrayResource(bytes) {
                @Override
                public String getFilename() {
                    return "transactions.xlsx";
                }
            };

            // 3. Body multipart
            MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
            body.add("file", fileAsResource);

            // 4. Header
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.MULTIPART_FORM_DATA);

            HttpEntity<MultiValueMap<String, Object>> requestEntity =
                    new HttpEntity<>(body, headers);

            // 5. Gửi request
            RestTemplate restTemplate = new RestTemplate();
            String url = "https://operably-wineless-adena.ngrok-free.dev/upload_csv";

            restTemplate.postForEntity(url, requestEntity, String.class);

            System.out.println("✔ FILE EXCEL đã gửi thành công!");

            return  "✔ FILE EXCEL đã gửi thành công!";

    }


}
