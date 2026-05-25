package com.example.demo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;


@Data
@Schema(description = "Register request payload")
public class RegisterRequest {

    @NotBlank(message = "Username is required")
    @Size(min = 3, max = 50, message = "Username must be between 3 and 50 characters")
    @Schema(
            description = "Username",
            example = "mahmoud123"
    )
    private String username;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    @Schema(
            description = "User email",
            example = "mahmoud@gmail.com"
    )
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 6, max = 100, message = "Password must be at least 6 characters")
    @Schema(
            description = "User password",
            example = "Password@123"
    )
    private String password;

    @NotBlank(message = "Role is required")
    @Pattern(
            regexp = "ADMIN|USER",
            message = "Role must be ADMIN or USER"
    )
    @Schema(
            description = "User role",
            example = "USER"
    )
    private String role;
}