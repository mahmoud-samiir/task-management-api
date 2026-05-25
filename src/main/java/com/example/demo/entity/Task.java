package com.example.demo.entity;

import com.example.demo.entity.enums.Status;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;

@Entity
@NoArgsConstructor
@Data
@Schema(description = "Task entity")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Task id", example = "1")
    private Long id;

    @Schema(
            description = "Task title",
            example = "Complete Spring Boot Project"
    )
    private String title;

    @Schema(
            description = "Task description",
            example = "Implement JWT Authentication"
    )
    private String description;

    @CreationTimestamp
    @Schema(
            description = "Task creation date",
            example = "2026-05-25"
    )
    private LocalDate createdAt;

    @Schema(
            description = "Current task status",
            example = "IN_PROGRESS"
    )
    private Status status;
}
