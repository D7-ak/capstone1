package com.example.ecommerce_system.Services;

import com.example.ecommerce_system.Models.Merchant;
import com.example.ecommerce_system.Models.MerchantStock;
import com.example.ecommerce_system.Models.Product;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Data
@AllArgsConstructor
@Service
public class MerchantStockService {
    private final ProductService productService;
    private final MerchantService merchantService;
    ArrayList<MerchantStock> merchantStocks = new ArrayList<>();


    public ArrayList<MerchantStock> getMerchantStock(){
        return merchantStocks;
    }

    public String addMerchantStock(MerchantStock merchantStock){
        ArrayList<Merchant> merchants = merchantService.getMerchants();
        ArrayList<Product> products = productService.getProducts();
        for(int i = 0;i<merchants.size();i++){
            if(merchants.get(i).getId().equals(merchantStock.getId())){
               for(int j=0;j<products.size();j++){
                   if(products.get(j).getId().equals(merchantStock.getProductID())){
                       merchantStocks.add(merchantStock);
                       return "merchant stock added";
                   }
               }
               return "product ID was not found";
            }
        }
        return "merchant ID was not found";
    }

    public String updateMerchantStock(String id,MerchantStock merchantStock){
        ArrayList<Merchant> merchants = merchantService.getMerchants();
        ArrayList<Product> products = productService.getProducts();
        for(int a = 0;a<merchantStocks.size();a++){
            if(merchantStocks.get(a).getId().equals(id)){
                for(int i = 0;i<merchants.size();i++){
                    if(merchants.get(i).getId().equals(merchantStock.getId())){
                        for(int j=0;j<products.size();j++){
                            if(products.get(j).getId().equals(merchantStock.getProductID())){
                                merchantStocks.set(a,merchantStock);
                                return "merchant stock updated";
                            }
                        }
                        return "product ID was not found";
                    }
                }
                return "merchant ID was not found";
            }
        }
        return "merchant stock ID was not found";
    }

    public boolean deleteMerchantStock(String id){
        for(int i=0;i<merchantStocks.size();i++){
            if(merchantStocks.get(i).getId().equals(id)){
                merchantStocks.remove(i);
                return true;
            }
        }
        return false;
    }
    /*******************************/

    public boolean reStock(String productID,String merchantID,int stock){
        for(MerchantStock ms:merchantStocks){
            if(ms.getMerchantID().equals(merchantID)&&ms.getProductID().equals(productID)){
                ms.setStock(ms.getStock()+stock);
                return true;
            }
        }
        return false;
    }
    /******************************************/

    public ArrayList<MerchantStock> allProductsByMerchant(String merchantID){
        ArrayList<MerchantStock> allStocks = new ArrayList<>();
        for(MerchantStock ms:merchantStocks){
            if(ms.getMerchantID().equals(merchantID)){
                allStocks.add(ms);
            }
        }
        return allStocks;
    }

    public Merchant findLargestStockMerchant(String productID){
        String merchantID ="";
        int maxStock =0;
        for(MerchantStock ms:merchantStocks){
            if(ms.getProductID().equals(productID)&&ms.getStock()>maxStock){
                maxStock=ms.getStock();
                merchantID=ms.getMerchantID();
            }
        }
        for(Merchant m:merchantService.getMerchants()){
            if(m.getId().equals(merchantID)){
                return m;
            }
        }
        return null;
    }


}
