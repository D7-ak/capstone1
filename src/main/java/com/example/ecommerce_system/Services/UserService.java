package com.example.ecommerce_system.Services;

import com.example.ecommerce_system.Models.Merchant;
import com.example.ecommerce_system.Models.MerchantStock;
import com.example.ecommerce_system.Models.Product;
import com.example.ecommerce_system.Models.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Service;

import java.util.AbstractQueue;
import java.util.ArrayList;

@Data
@AllArgsConstructor
@Service
public class UserService {
    ArrayList<User> users = new ArrayList<>();

    private final MerchantService merchantService;
    private final ProductService productService;
    private final MerchantStockService merchantStockService;

    public ArrayList<User> getUsers(){
        return users;
    }

    public void addUser(User user){
        users.add(user);
    }

    public boolean updateUser(String id,User user){
        for(int i=0;i<users.size();i++){
            if(users.get(i).getId().equals(id)){
                users.set(i,user);
                return true;
            }
        }
        return false;
    }

    public boolean deleteUser(String id){
        for(int i=0;i<users.size();i++){
            if(users.get(i).getId().equals(id)){
                users.remove(i);
                return true;
            }
        }
        return false;
    }

    public String purchase(String userID, String productID, String merchantID){
        User user = null;
        for(User u:users){
            if(u.getId().equals(userID)){
                user=u;
                break;
            }
        }
        if(user==null){return "user ID was not found";}
        /*********************************************/
        ArrayList<Product> products = productService.getProducts();
        Product product = null;
        for (Product p:products){
            if(p.getId().equals(productID)){
                product=p;
                break;
            }
        }
        if(product==null){return "product ID was not found";}
        /*******************************************/
        ArrayList<Merchant> merchants = merchantService.getMerchants();
        Merchant merchant = null;
        for (Merchant m :merchants){
            if(m.getId().equals(merchantID)){
                merchant =m;
                break;
            }
        }
        if(merchant == null){return "merchant ID was not found";}
        /*******************************************/
        ArrayList<MerchantStock> merchantStocks = merchantStockService.getMerchantStock();
        MerchantStock merchantStock = null;
        for(MerchantStock ms:merchantStocks){
            if(ms.getMerchantID().equals(merchant.getId())&&ms.getProductID().equals(product.getId())){
                merchantStock=ms;
                break;
            }
        }
        if(merchantStock==null){return "merchant doesn't sell this product";}
        /***********************************************************/
        if(merchantStock.getStock()<1){return "product out of stock ";}
        if(user.getBalance()<product.getPrice()){return "insufficient balance ";}
        user.setBalance(user.getBalance()-product.getPrice());
        merchantStock.setStock(merchantStock.getStock() -1);
        return "purchased successfully";
    }
    /********************************************/

    public boolean addBalance(String userId,double extraAmount){
        for (User u:users){
            if(u.getId().equals(userId)){
                u.setBalance(u.getBalance()+extraAmount);
                return true;
            }
        }
        return false;
    }

}
