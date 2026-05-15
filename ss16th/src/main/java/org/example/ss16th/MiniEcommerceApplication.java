package org.example.ss16th;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MiniEcommerceApplication {

    public static void main(String[] args) {
        SpringApplication.run(MiniEcommerceApplication.class, args);
        System.out.println("=======================================");
        System.out.println("HỆ THỐNG THƯƠNG MẠI ĐIỆN TỬ ĐÃ KHỞI CHẠY!");
        System.out.println("TRUY CẬP: http://localhost:8080/products");
        System.out.println("=======================================");
    }

}