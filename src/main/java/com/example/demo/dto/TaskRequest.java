package com.example.demo.dto;

import com.example.demo.entity.enums.Status;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Data;

@Data
@Schema(description = "Task creation/update request")
public class TaskRequest {

    @NotBlank(message = "Title is required")
    @Size(min = 3, max = 100, message = "Title must be between 3 and 100 characters")
    @Schema(
            description = "Task title",
            example = "Finish Spring Boot project"
    )
    private String title;

    @Size(max = 500, message = "Description cannot exceed 500 characters")
    @Schema(
            description = "Task description",
            example = "Implement JWT authentication and Swagger documentation"
    )
    private String description;

    @NotNull(message = "Status is required")
    @Schema(
            description = "Task status",
            example = "IN_PROGRESS"
    )
    private Status status;
}