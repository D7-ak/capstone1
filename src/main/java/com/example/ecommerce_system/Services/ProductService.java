package com.example.ecommerce_system.Services;

import com.example.ecommerce_system.Models.Category;
import com.example.ecommerce_system.Models.Product;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Data
@AllArgsConstructor
@Service
public class ProductService {
    ArrayList<Product> products = new ArrayList<>();
    private final CategoryService categoryService;


    public ArrayList<Product> getAll(){
        return products;
    }

    public boolean addProduct(Product product){
        ArrayList<Category> allCat = categoryService.getCategories();
        for(Category c:allCat){
            if (c.getId().equals(product.getCategoryID())){
                products.add(product);
                return true;
            }
        }
        return false;
    }

    public String updateProduct(String id,Product product){
        ArrayList<Category> allCat = categoryService.getCategories();
        for(int i =0;i<allCat.size();i++){
            if(allCat.get(i).getId().equals(product.getId())){
                for(int j =0;j<products.size();j++){
                    if(products.get(j).getId().equals(id)){
                        products.set(i,product);
                        return "product updated successfully";
                    }
                }
                return "product ID was not found";
            }
        }
        return "category ID was not found";
    }

    public boolean deleteProduct(String id){
        for(int i =0;i<products.size();i++){
            if(products.get(i).getId().equals(id)){
                products.remove(i);
                return true;
            }
        }
        return false;
    }
    /*************************************/

    public ArrayList<Product> filterByCategory(String categoryID){
        ArrayList<Product> filtered = new ArrayList<>();
        for(Product p:products){
            if(p.getCategoryID().equals(categoryID)){
                filtered.add(p);
            }
        }
        return filtered;
    }

    public ArrayList<Product> filterByPrice(double price){
        ArrayList<Product> filtered = new ArrayList<>();
        for(Product p:products){
            if(p.getPrice()<=price){
                filtered.add(p);
            }
        }
        return filtered;
    }


}
