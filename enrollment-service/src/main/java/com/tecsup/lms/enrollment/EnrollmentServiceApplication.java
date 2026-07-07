package com.tecsup.lms.enrollment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// scanBasePackages amplía el scan a com.tecsup.lms para detectar
// los @Component de lms-common (KafkaEventPublisher, etc.)
@SpringBootApplication(scanBasePackages = "com.tecsup.lms")
public class EnrollmentServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(EnrollmentServiceApplication.class, args);
    }
}
