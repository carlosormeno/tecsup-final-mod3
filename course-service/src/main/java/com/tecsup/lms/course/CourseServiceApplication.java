package com.tecsup.lms.course;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Course Service Application
 * Microservicio de Courseos con Clean Architecture
 */
// scanBasePackages amplía el scan a todo com.tecsup.lms para que Spring
// detecte los @Component de lms-common (ej: KafkaEventPublisher)
@SpringBootApplication(scanBasePackages = "com.tecsup.lms")
public class CourseServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CourseServiceApplication.class, args);
    }
}
