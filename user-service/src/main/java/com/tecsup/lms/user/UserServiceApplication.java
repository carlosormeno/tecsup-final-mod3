package com.tecsup.lms.user;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * User Service Application
 * Microservicio de usuarios con Clean Architecture
 */
// scanBasePackages necesario para que Spring detecte clases generadas por MapStruct con DevTools
@SpringBootApplication(scanBasePackages = "com.tecsup.lms")
public class UserServiceApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(UserServiceApplication.class, args);
    }
}
