package com.yourssu.gomoku;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.yourssu")
public class GomokuApplication {

    public static void main(String[] args) {
        SpringApplication.run(GomokuApplication.class, args);
    }
}
