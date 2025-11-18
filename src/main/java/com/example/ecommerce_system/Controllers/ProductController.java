package com.example.ecommerce_system.Controllers;

import com.example.ecommerce_system.ApiResponse.ApiResponse;
import com.example.ecommerce_system.Models.Product;
import com.example.ecommerce_system.Models.User;
import com.example.ecommerce_system.Services.ProductService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/product")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @GetMapping("/get")
    public ResponseEntity<?> getProducts(){
        ArrayList<Product> products = productService.getProducts();
        if(products.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("no products yet"));
        }
        return ResponseEntity.status(200).body(products);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addProduct(@RequestBody @Valid Product product, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        boolean isCat = productService.addProduct(product);
        if(!isCat){
            return ResponseEntity.status(400).body(new ApiResponse("category ID was not found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("product added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable String id, @RequestBody @Valid Product product,Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        String message = productService.updateProduct(id,product);
        if(message.equals("product updated successfully")){
            return ResponseEntity.status(200).body(message);
        }
        return ResponseEntity.status(400).body(message);
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable String id){
        boolean isDeleted = productService.deleteProduct(id);
        if(!isDeleted){
            return ResponseEntity.status(400).body(new ApiResponse("product ID was not found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("product deleted successfully"));
    }

    /*******************************************/

    @GetMapping("/get-by-category/{categoryID}")
    public ResponseEntity<?> filterByCategory(@PathVariable String categoryID){
        ArrayList<Product> products = productService.filterByCategory(categoryID);
        if(products.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("this category is empty"));
        }
        return ResponseEntity.status(200).body(products);
    }

    @GetMapping("/get-by-price/{maxPrice}")
    public ResponseEntity<?> getByPrice(@PathVariable @Positive double maxPrice){
        ArrayList<Product> products = productService.filterByPrice(maxPrice);
        if(products.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("no products less than given price"));
        }
        return ResponseEntity.status(200).body(products);
    }
}
