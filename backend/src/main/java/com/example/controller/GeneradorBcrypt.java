package com.example.controller;


import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class GeneradorBcrypt {

    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        String rawPassword = "1234";
        String encodedPassword = encoder.encode(rawPassword);

        System.out.println("==========================================");
        System.out.println("Texto plano: " + rawPassword);
        System.out.println("BCrypt hash: " + encodedPassword);
        System.out.println("==========================================");
    }
}
