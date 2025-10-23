package com.example.codebase.codebase.controller;

import com.example.codebase.codebase.dto.request.*;
import com.example.codebase.codebase.dto.response.ApiResponse;
import com.example.codebase.codebase.dto.response.AuthenticationResponse;
import com.example.codebase.codebase.dto.response.IntrospectResponse;
import com.example.codebase.codebase.service.AuthenticationService;
import com.nimbusds.jose.JOSEException;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.text.ParseException;

@RestController
@RequestMapping("authen")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AuthenticationController {
    AuthenticationService service;
    @PostMapping()
    public ApiResponse<AuthenticationResponse> authenticate(@RequestBody AuthenticationRequest request) {
        AuthenticationResponse result = service.authenticate(request);
//        AuthenticationResponse response = AuthenticationResponse.builder()
//                .authenticated(result)
//                .build();
//        ApiResponse response1 = ApiResponse.builder()
//                .result(response)
//                    .build();
        ApiResponse response = ApiResponse.builder()
                .result(result)
                .build();
        return  response;
    }

    @PostMapping("introspect")
    ApiResponse<IntrospectResponse> introspect(@RequestBody IntrospectRequest request) throws ParseException, JOSEException {
        IntrospectResponse result = service.introspect(request);
        return ApiResponse.<IntrospectResponse>builder()
                .result(result)
                .build();
    }

    @PostMapping("logout")
    ApiResponse<Void> logOut (@RequestBody TokenRequest token) throws  JOSEException, ParseException {
        service.logOut(token);
        return ApiResponse.<Void>builder()
                .build();
    }

    @PostMapping("refresh")
    public ApiResponse<AuthenticationResponse> refreshToken(@RequestBody RefreshToken request)
            throws ParseException, JOSEException {
        AuthenticationResponse result = service.refreshToken(request);
        ApiResponse response = ApiResponse.builder()
                .result(result)
                .build();
        return  response;
    }

}
