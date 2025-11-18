package com.example.ecommerce_system.Models;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MerchantStock {

    @NotEmpty(message = "id must not be empty")
    private String id;
    @NotEmpty(message = "product ID must not be empty")
    private String productID;
    @NotEmpty(message = "merchant ID must not be empty")
    private String merchantID;
    @NotNull(message = "stock must not be empty")
    @Min(value = 10,message = "stock minimum value is 10")
    private int stock;
}
