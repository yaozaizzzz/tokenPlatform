package com.example.tokenplatform;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class TokenPlatformApplication {
    public static void main(String[] args) { SpringApplication.run(TokenPlatformApplication.class, args); }
}

