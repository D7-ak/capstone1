package com.example.ecommerce_system.Controllers;

import com.example.ecommerce_system.ApiResponse.ApiResponse;
import com.example.ecommerce_system.Models.Merchant;
import com.example.ecommerce_system.Models.Product;
import com.example.ecommerce_system.Models.User;
import com.example.ecommerce_system.Services.UserService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping("/get")
    public ResponseEntity<?> getUsers(){
        ArrayList<User> users = userService.getUsers();
        if(users.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("no users yet"));
        }
        return ResponseEntity.status(200).body(users);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addUser(@RequestBody @Valid User user, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        userService.addUser(user);
        return ResponseEntity.status(200).body(new ApiResponse("user added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable String id,@RequestBody @Valid User user,Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        boolean isUpdated = userService.updateUser(id,user);
        if(!isUpdated){
            return ResponseEntity.status(400).body(new ApiResponse("user ID was not found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("user updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable String id){
        boolean isDeleted = userService.deleteUser(id);
        if(!isDeleted){
            return ResponseEntity.status(400).body(new ApiResponse("user ID was not found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("user deleted successfully"));
    }

    @PutMapping("/purchase/{userID}/{productID}/{merchantID}")
    public ResponseEntity<?> purchase(@PathVariable String userID,@PathVariable String productID,@PathVariable String merchantID){
        String message = userService.purchase(userID,productID,merchantID);
        if(message.equals("purchased successfully")){
            return ResponseEntity.status(200).body(message);
        }
        return ResponseEntity.status(400).body(message);
    }
    /*************************************/

    @PutMapping("/add-balance/{userID}/{extraAmount}")
    public ResponseEntity<?> addBalance(@PathVariable String userID,@PathVariable double extraAmount){
        boolean isAdded = userService.addBalance(userID,extraAmount);
        if(!isAdded){
            return ResponseEntity.status(400).body(new ApiResponse("user ID was not found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("balance added successfully"));
    }



}

