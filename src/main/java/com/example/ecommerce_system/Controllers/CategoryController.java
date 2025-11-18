package com.example.ecommerce_system.Controllers;

import com.example.ecommerce_system.ApiResponse.ApiResponse;
import com.example.ecommerce_system.Models.Category;
import com.example.ecommerce_system.Services.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/category")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;

    @GetMapping("/get")
    public ResponseEntity<?> getCategory(){
        ArrayList<Category> categories = categoryService.getCategories();
        if(categories.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("no categories yet"));
        }
        return ResponseEntity.status(200).body(categories);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addCategory(@RequestBody @Valid Category category, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        categoryService.addCategory(category);
        return ResponseEntity.status(200).body(new ApiResponse("category added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCategory(@PathVariable String id,@RequestBody @Valid Category category,Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        boolean isUpdated = categoryService.updateCategory(id,category);
        if(!isUpdated){
            return ResponseEntity.status(400).body(new ApiResponse("id was not fount"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("category updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCategory(@PathVariable String id){
        boolean isDeleted = categoryService.deleteCategory(id);
        if(!isDeleted){
            return ResponseEntity.status(400).body(new ApiResponse("id was not found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("category deleted successfully"));
    }
}
