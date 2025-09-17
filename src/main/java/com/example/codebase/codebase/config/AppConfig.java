package com.example.codebase.codebase.config;

import com.example.codebase.codebase.entity.User;
import com.example.codebase.codebase.enums.Role;
import com.example.codebase.codebase.repository.UserRepositoty;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.HashSet;

@Configuration
@Slf4j
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AppConfig {

    PasswordEncoder passwordEncoder;

    @Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();

    }



    @Bean
    ApplicationRunner applicationRunner( UserRepositoty userRepositoty) {

        return args -> {
            if (userRepositoty.findByUsername("admin").isEmpty()) {
                HashSet<String> role = new HashSet<>();
                role.add(Role.ADMIN.name());
                User user = User.builder()
                        .username("admin")
                        .password(passwordEncoder.encode("admin"))
//                        .role(role)
                        .build();
                userRepositoty.save(user);
                log.warn("Create admin account successfully");
            }
        }  ;

    }

}
