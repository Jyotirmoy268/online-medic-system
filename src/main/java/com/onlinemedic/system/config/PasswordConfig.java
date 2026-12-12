package com.onlinemedic.system.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class PasswordConfig {
    @Bean
    public PasswordEncoder passwordEncoder() {

        return new BCryptPasswordEncoder();
    }
}
/*
        @Configuration -> Tells Spring that this is a configuration class.
        @Bean -> Tells Spring to create and manage the returned object.
        PasswordEncoder ->	An interface for password hashing and verification.
        BCryptPasswordEncoder -> A class that implements the PasswordEncoder interface.

        encode():
              Used during registration to hash the password.
              ex- String hashedPassword = passwordEncoder.encode(password);


        matches():
               Used during login to verify the password.
               ex- boolean result = passwordEncoder.matches(password, hashedPassword);
 */