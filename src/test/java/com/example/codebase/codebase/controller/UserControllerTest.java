package com.example.codebase.codebase.controller;

import com.example.codebase.codebase.dto.request.UserRequest;
import com.example.codebase.codebase.dto.response.UserResponse;
import com.example.codebase.codebase.service.UserService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.assertj.MockMvcTester;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import java.time.LocalDate;

@Slf4j
// @SpringBootTest: khởi chạy toàn bộ context Spring Boot thật (nhưng không bật server thật)
@SpringBootTest
//@AutoConfigureMockMvc: giúp inject MockMvc, là công cụ mô phỏng HTTP request (GET, POST, PUT, DELETE) đến controller mà không cần chạy server thật.
@AutoConfigureMockMvc
public class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UserService userService;

    private UserRequest request;
    private UserResponse userResponse;
    private LocalDate dob;
    @BeforeEach
    void initData(){
        dob = LocalDate.of(1990,1,12);
       request = UserRequest.builder()
               .username("linh")
               .password("12345678")
               .dob(dob)
               .build();

       userResponse = UserResponse.builder()
               .username("test1")
               .dob(dob)
               .build();
    }



    @Test
//
    void signUp_validRequest_sucess() throws Exception {
//        GIVEN
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        String content = objectMapper.writeValueAsString(request);

//        → Khi controller gọi userService.SignUp(...), thì mock service này sẽ trả về chuỗi "Sucess".
        Mockito.when(userService.SignUp(ArgumentMatchers.any())).thenReturn("Success");

//        WHEN, THEN
        mockMvc.perform(MockMvcRequestBuilders
                .post("/user")
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .content(content))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("code").value(1000)

        );

    }
}
