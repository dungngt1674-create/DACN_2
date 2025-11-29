package com.example.codebase.codebase.config;

import java.util.Date;
import java.util.HashSet;

import com.example.codebase.codebase.entity.Role;
import com.example.codebase.codebase.repository.RoleRepository;
import lombok.experimental.NonFinal;
import org.modelmapper.ModelMapper;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.codebase.codebase.entity.User;
import com.example.codebase.codebase.repository.UserRepositoty;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;

@Configuration
@Slf4j
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AppConfig {

    PasswordEncoder passwordEncoder;


    @Bean
    ApplicationRunner applicationRunner(UserRepositoty userRepositoty, RoleRepository roleRepository ) {

        return args -> {
            if (userRepositoty.findByUsername("admin").isEmpty()) {
                Role role = Role.builder()
                        .name("ADMIN")
                        .description("ADMIN")
                        .build();
                roleRepository.save(role);

                Role role_u = Role.builder()
                        .name("USER")
                        .description("USER")
                        .build();
                roleRepository.save(role_u);
                var roles = new HashSet<Role>();

                roles.add(role);

                User user = User.builder()
                        .username("admin")
                        .idFE("admin" + new Date().toString())
                        .password(passwordEncoder.encode("admin"))
                        .role(roles)
                        .build();
                userRepositoty.save(user);
                log.warn("Create admin account successfully");
            }
        };
    }
}
