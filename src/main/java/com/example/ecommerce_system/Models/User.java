package com.example.ecommerce_system.Models;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class User {
    @NotEmpty(message = "id must not be empty")
    private String id;
    @NotEmpty
    @Size(min = 5)
    private String userName;
    @NotEmpty
    @Pattern(regexp = "^(?=.*[A-Za-z])(?=.*\\d).{7,}$")
    private String password;
    @Email
    @NotEmpty
    private String email;
    @NotEmpty
    @Pattern(regexp = "^(Admin|Customer)$")
    private String role;
    @NotNull
    @Positive
    private double balance;
}
