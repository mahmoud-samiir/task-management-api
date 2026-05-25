package com.example.demo.dto;

import com.example.demo.entity.enums.Status;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;


@Data
@Builder
@Schema(description = "Task response payload")
public class TaskResponse {

    @Schema(
            description = "Task id",
            example = "1"
    )
    private Long id;

    @Schema(
            description = "Task title",
            example = "Finish Spring Boot project"
    )
    private String title;

    @Schema(
            description = "Task description",
            example = "Implement JWT authentication and Swagger documentation"
    )
    private String description;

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