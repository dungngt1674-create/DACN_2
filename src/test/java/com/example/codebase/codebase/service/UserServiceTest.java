package com.example.codebase.codebase.service;

import com.example.codebase.codebase.dto.request.UserRequest;
import com.example.codebase.codebase.dto.response.UserResponse;
import com.example.codebase.codebase.entity.User;
import com.example.codebase.codebase.exception.AppException;
import com.example.codebase.codebase.exception.ErrorCode;
import com.example.codebase.codebase.repository.UserRepositoty;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDate;

@Slf4j
@SpringBootTest
@AutoConfigureMockMvc
public class UserServiceTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserService userService;

    @MockitoBean
    private UserRepositoty repositoty;

    private UserRequest request;

    private User user;
    PasswordEncoder passwordEncoder;

//    private UserRequest request;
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

        user = User.builder()
                .username("linh")
                .dob(dob)
                .build();
    }





    @Test
    void signUp_Valid_Sucess(){
//        GIVEN

        Mockito.when(repositoty.existsByUsername(ArgumentMatchers.anyString())).thenReturn(false);
        Mockito.when(repositoty.save(ArgumentMatchers.any())).thenReturn(user);
//        WHEN
      var response =  userService.SignUp(request);

//        THEN
        assertThat(response).isEqualTo("Success");



    }


    @Test
    void signUp_userExisted_Sucess(){
//        GIVEN

        Mockito.when(repositoty.existsByUsername(ArgumentMatchers.anyString())).thenReturn(true);
//        WHEN
        var response =  Assertions.assertThrows(AppException.class,
                () ->userService.SignUp(request));

//        THEN
        assertThat(response.getErrorCode().getCode()).isEqualTo(1001);



    }
}
