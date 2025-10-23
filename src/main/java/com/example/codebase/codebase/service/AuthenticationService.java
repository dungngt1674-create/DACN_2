package com.example.codebase.codebase.service;

import com.example.codebase.codebase.dto.request.*;
import com.example.codebase.codebase.dto.response.ApiResponse;
import com.example.codebase.codebase.dto.response.AuthenticationResponse;
import com.example.codebase.codebase.dto.response.IntrospectResponse;
import com.example.codebase.codebase.entity.InvalidateToken;
import com.example.codebase.codebase.entity.User;
import com.example.codebase.codebase.exception.AppException;
import com.example.codebase.codebase.exception.ErrorCode;
import com.example.codebase.codebase.repository.InvalidTokenRepository;
import com.example.codebase.codebase.repository.UserRepositoty;
import com.nimbusds.jose.*;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jose.crypto.MACVerifier;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.experimental.NonFinal;
//import lombok.var;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.CollectionUtils;

import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.*;

@Service
@Slf4j
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class AuthenticationService {

    @NonFinal
    @Value("${app.secret-key}")
    protected String SIGNER_KEY;

    @NonFinal
    @Value("${app.valid-duration}")
    protected long VALIDEXPIRATION;


    @NonFinal
    @Value("${app.refreshtime}")
    protected long  REFRESHTIME;

//    ModelMapper mapper;
    UserRepositoty repositoty;

    PasswordEncoder encoder;

    InvalidTokenRepository invalidTokenRepository;

    public AuthenticationResponse authenticate(AuthenticationRequest request) {
        User user = repositoty.findByUsername(request.getUsername())
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));
        boolean authenticated = encoder.matches(request.getPassword(), user.getPassword());

        if (!authenticated) {
            throw new AppException(ErrorCode.UNAUTHENTICATD);
        }
        return AuthenticationResponse.builder()
                .authenticated(true)
                .token(generateToken(user))
                .build();
    }

    // examine token
    public IntrospectResponse introspect(IntrospectRequest request) throws JOSEException, ParseException {
        var token = request.getToken();
        boolean isValid = true;
        try {
            verifyToken(token, false);

        } catch (AppException exception){
            isValid = false;
        }
        return IntrospectResponse.builder()
                .valid(isValid)
                .build();
    }

    private String generateToken(User user) {
        JWSHeader jwsHeader = new JWSHeader(JWSAlgorithm.HS512);
        JWTClaimsSet jwtClaimsSet = new JWTClaimsSet.Builder()
                .subject(user.getUsername())
                .issuer("test.com")
                .issueTime(new Date())
                .expirationTime(new Date(Instant.now().plus(VALIDEXPIRATION, ChronoUnit.SECONDS).toEpochMilli()))
                .jwtID(UUID.randomUUID().toString())
                .claim("scope", buildScope(user))
                .build();
        Payload payload = new Payload(jwtClaimsSet.toJSONObject());
        JWSObject jwsObject = new JWSObject(jwsHeader, payload);
        try {
            jwsObject.sign(new MACSigner(SIGNER_KEY.getBytes()));
            return jwsObject.serialize();
        } catch (JOSEException e) {

            log.error("Cannot create token", e);
            throw new RuntimeException(e);
        }
    }

    private String buildScope(User user) {
        StringJoiner stringJoiner = new StringJoiner(" ");
        if (!CollectionUtils.isEmpty(user.getRole()))
            user.getRole().forEach(role -> {
                        stringJoiner.add("ROLE_" + role.getName());
                        if (!CollectionUtils.isEmpty(role.getPermissions()))
                            role.getPermissions().forEach(
                                    permission -> stringJoiner.add(permission.getName()));
                    }

            );

        return stringJoiner.toString();

    }

    public void logOut(TokenRequest token)  throws JOSEException, ParseException {
        var invalToken = token.getToken();
        try {
            var parsedtoken =  verifyToken(invalToken, true);

            String jId = parsedtoken.getJWTClaimsSet().getJWTID();
            Date expiration = parsedtoken.getJWTClaimsSet().getExpirationTime();

            InvalidateToken invalidateToken = InvalidateToken.builder()
                    .id(jId)
                    .expirationTime(expiration)
                    .build();

            invalidTokenRepository.save(invalidateToken);
        }
        catch (AppException e) {
            log.info("Token already expired");
        }

    }

    public SignedJWT verifyToken(String token, boolean isRefresh) throws JOSEException, ParseException {
        JWSVerifier verifier = new MACVerifier(SIGNER_KEY.getBytes());
        SignedJWT signedJWT = SignedJWT.parse(token);
        Date expireTime =   isRefresh?
               new Date( signedJWT.getJWTClaimsSet().getIssueTime().toInstant().plus(REFRESHTIME, ChronoUnit.SECONDS).toEpochMilli()) :  // tính thời gian hết hạn của refresh token
                signedJWT.getJWTClaimsSet().getExpirationTime();

        var verified = signedJWT.verify(verifier);

        if (!verified && expireTime.after(new Date()))
            throw new AppException(ErrorCode.UNAUTHENTICATD);

        if (invalidTokenRepository.existsById(signedJWT.getJWTClaimsSet().getJWTID()))
            throw new AppException(ErrorCode.UNAUTHENTICATD);

        return signedJWT;
    }

    public AuthenticationResponse refreshToken (RefreshToken token) throws ParseException, JOSEException {
        var parseToken = verifyToken(token.getToken(), true);
        var jit = parseToken.getJWTClaimsSet().getJWTID();
        var expiryTime = parseToken.getJWTClaimsSet().getExpirationTime();




        InvalidateToken invalidateToken = InvalidateToken.builder()
                .id(jit)
                .expirationTime(expiryTime)
                .build();
        invalidTokenRepository.save(invalidateToken);

        User user = repositoty.findByUsername(parseToken.getJWTClaimsSet().getSubject())
                .orElseThrow(() -> new AppException(ErrorCode.UNAUTHENTICATD));

        var newToken = generateToken(user);

        return AuthenticationResponse.builder()
                .token(newToken)
                .authenticated(true)
                .build();


    }
}
