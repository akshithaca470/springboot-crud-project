package com.learnwithiftekar.spring_boot_rest_api.repository;

import com.learnwithiftekar.spring_boot_rest_api.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository <Product,Long>{
    // Find Product by Category
    List<Product>findProductByCategory(String name);

    //Find Product by price less or equal to maxprice
    List<Product>findProuctByPriceLessThanEqual(Double maxprice);

    //Find Product Containing name
    List<Product>findProductByNameContainingIgnoreCase(String name);
}
