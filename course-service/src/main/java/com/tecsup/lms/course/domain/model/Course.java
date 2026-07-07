package com.tecsup.lms.course.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Course Domain Model (Core Business Entity)
 * Esta es la entidad de dominio pura, sin dependencias de frameworks
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Course {
    
    private Long id;
    private String title;
    private String description;
    private Boolean published;
    private LocalDateTime createdAt;

    public boolean isValid() {
        return title != null && !title.trim().isEmpty();
    }
}
