package com.tecsup.lms.payment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// scanBasePackages amplía el scan a com.tecsup.lms para detectar
// los @Component de lms-common (KafkaEventPublisher, etc.)
@SpringBootApplication(scanBasePackages = "com.tecsup.lms")
public class PaymentServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(PaymentServiceApplication.class, args);
    }
}
