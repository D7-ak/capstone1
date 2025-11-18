package com.example.ecommerce_system.Controllers;

import com.example.ecommerce_system.ApiResponse.ApiResponse;
import com.example.ecommerce_system.Models.Merchant;
import com.example.ecommerce_system.Models.MerchantStock;
import com.example.ecommerce_system.Services.MerchantStockService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/merchant-stock")
@RequiredArgsConstructor
public class MerchantStockController {
    private final MerchantStockService merchantStockService;

    @GetMapping("/get")
    public ResponseEntity<?> getMerchantStock(){
        ArrayList<MerchantStock> merchantStocks = merchantStockService.getMerchantStock();
        if(merchantStocks.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("no merchant stock yet"));
        }
        return ResponseEntity.status(200).body(merchantStocks);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addMerchantStock(@RequestBody @Valid MerchantStock merchantStock, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        String message = merchantStockService.addMerchantStock(merchantStock);
        if(message.equals("merchant stock added")){
            return ResponseEntity.status(200).body(message);
        }
        return ResponseEntity.status(400).body(message);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateMerchantStock(@PathVariable String id,@RequestBody @Valid MerchantStock merchantStock,Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        String message = merchantStockService.updateMerchantStock(id,merchantStock);
        if(message.equals("merchant stock updated")){
            return ResponseEntity.status(200).body(message);
        }
        return ResponseEntity.status(400).body(message);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMerchantStock(@PathVariable String id){
        boolean isDeleted = merchantStockService.deleteMerchantStock(id);
        if(!isDeleted){
            return ResponseEntity.status(400).body(new ApiResponse("id was not found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("Merchant Stock deleted successfully"));
    }

    @PutMapping("/restock/{productID}/{merchantID}/{stock}")
    public ResponseEntity<?> reStock(@PathVariable String productID,@PathVariable String merchantID,@PathVariable int stock){
        boolean isStock = merchantStockService.reStock(productID,merchantID,stock);
        if(!isStock){
            return ResponseEntity.status(400).body(new ApiResponse("Merchant stock not found for given product and merchant"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("stock added successfully"));
    }
    /***************************/

    @GetMapping("/get-all-stock-for-merchant/{merchantID}")
    public ResponseEntity<?> allProductsByMerchant(@PathVariable String merchantID){
        ArrayList<MerchantStock> allStocks = merchantStockService.allProductsByMerchant(merchantID);
        if(allStocks.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("this merchant has no stock yet"));
        }
        return ResponseEntity.status(200).body(allStocks);
    }

    @GetMapping("/get-best-merchant/{productID}")
    public ResponseEntity<?> findLargestStockMerchant(@PathVariable String productID){
        Merchant merchant = merchantStockService.findLargestStockMerchant(productID);
        if(merchant==null){
            return ResponseEntity.status(400).body(new ApiResponse("no merchant sells this product"));
        }
        return ResponseEntity.status(200).body(merchant);
    }
}
