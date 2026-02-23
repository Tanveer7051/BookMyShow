package com.cfs.bms.security;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class Config {

    @Bean
    public PasswordEncoder passwordEncoder() {
        System.out.println("passwordEncoder bean created");
        return new BCryptPasswordEncoder();
    }

    @Bean
    public ModelMapper modelMapper() {
        System.out.println("modelMapper bean created");
        return new ModelMapper();
    }

}
