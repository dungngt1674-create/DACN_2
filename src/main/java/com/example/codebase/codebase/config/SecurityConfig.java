package com.example.codebase.codebase.config;

import com.example.codebase.codebase.enums.Role;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.web.SecurityFilterChain;

import javax.crypto.spec.SecretKeySpec;

@Configuration

@EnableMethodSecurity
public class SecurityConfig {

    private final String[] PUBLIC_ENPOINT = {"/user/**","/authen/**","/api/v1/**"};

//    @Value("${app.secret-key}")
//    private String singerKey;

    @Autowired
    private CustomerJwtDecoder customerJwtDecoder;
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // 🔹 tắt CSRF (chỉ nên dùng cho REST API, không dùng cho web form)
                .csrf(AbstractHttpConfigurer::disable)

                // 🔹 cấu hình quyền truy cập
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(HttpMethod.POST,PUBLIC_ENPOINT).permitAll()  // cho phép không cần login

                        .anyRequest().authenticated() // các request khác phải login
                )
                // 🔹 tắt form login mặc định
                .formLogin(AbstractHttpConfigurer::disable)

                // 🔹 tắt HTTP Basic Auth
                .httpBasic(AbstractHttpConfigurer::disable);
        // cấu hình cho Resource Server filter chain
            http.oauth2ResourceServer(oauth2 ->
                    oauth2.jwt(jwtConfigurer ->
                            jwtConfigurer.decoder(customerJwtDecoder)
                                         .jwtAuthenticationConverter(jwtAuthenticationConverter())

                    ))
                    // config cho loi 401
                    .exceptionHandling(ex ->
                            ex.authenticationEntryPoint(new JwtImplementAuthenticationEntryPoint() ))
            ;
        return http.build();
    }
    @Bean
    JwtAuthenticationConverter jwtAuthenticationConverter() {
        JwtGrantedAuthoritiesConverter jwtGrantedAuthoritiesConverter = new JwtGrantedAuthoritiesConverter();
        jwtGrantedAuthoritiesConverter.setAuthorityPrefix("");
        JwtAuthenticationConverter jwtAuthenticationConverter = new JwtAuthenticationConverter();
        jwtAuthenticationConverter.setJwtGrantedAuthoritiesConverter(jwtGrantedAuthoritiesConverter);
        return jwtAuthenticationConverter;
    }
//    @Bean
//    JwtDecoder jwtDecoder(){
//        SecretKeySpec secretKeySpec = new SecretKeySpec(singerKey.getBytes(), "HS512");
//
//        return NimbusJwtDecoder
//                .withSecretKey(secretKeySpec)
//                .macAlgorithm(MacAlgorithm.HS512)
//                .build();
//
//    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

}
