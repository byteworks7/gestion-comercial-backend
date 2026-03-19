package com.example.gestion.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordHashGenerator {

    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        System.out.println("admin123 -> " + encoder.encode("admin123"));
        System.out.println("ventas123 -> " + encoder.encode("ventas123"));
        System.out.println("almacen123 -> " + encoder.encode("almacen123"));
    }
}