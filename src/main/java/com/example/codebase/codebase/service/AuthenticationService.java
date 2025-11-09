package com.example.codebase.codebase.service;

import java.text.ParseException;

import com.example.codebase.codebase.dto.request.AuthenticationRequest;
import com.example.codebase.codebase.dto.request.IntrospectRequest;
import com.example.codebase.codebase.dto.request.RefreshToken;
import com.example.codebase.codebase.dto.request.TokenRequest;
import com.example.codebase.codebase.dto.response.AuthenticationResponse;
import com.example.codebase.codebase.dto.response.IntrospectResponse;
import com.nimbusds.jose.JOSEException;
import com.nimbusds.jwt.SignedJWT;

public interface AuthenticationService {
    AuthenticationResponse authenticate(AuthenticationRequest request);

    IntrospectResponse introspect(IntrospectRequest request) throws JOSEException, ParseException;

    void logOut(TokenRequest token) throws JOSEException, ParseException;

    SignedJWT verifyToken(String token, boolean isRefresh) throws JOSEException, ParseException;

    AuthenticationResponse refreshToken(RefreshToken token) throws ParseException, JOSEException;
}
