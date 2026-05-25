package com.example.demo.entity;

import com.example.demo.entity.enums.Role;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@Data
@Table(name = "users")
@Schema(description = "User entity")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "User id", example = "1")
    private Long id;

    @Schema(
            description = "Username",
            example = "mahmoud123"
    )
    private String username;

    @Schema(
            description = "User email",
            example = "mahmoud@gmail.com"
    )
    private String email;

    @Schema(
            description = "Encrypted user password",
            example = "$2a$10$..."
    )
    private String password;

    @Schema(
            description = "User role",
            example = "USER"
    )
    private Role role;
}