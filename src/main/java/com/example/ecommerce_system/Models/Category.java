package com.example.ecommerce_system.Models;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Category   {
    @NotEmpty(message = "id must not be empty")
    private String id;
    @NotEmpty(message = "name must not be empty")
    @Size(min = 3,message = "name must be more than 3 characters")
    private String name;
}
