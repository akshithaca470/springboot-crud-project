package com.learnwithiftekar.spring_boot_rest_api.services;

import com.learnwithiftekar.spring_boot_rest_api.dto.RequestDto;
import com.learnwithiftekar.spring_boot_rest_api.model.Product;
import com.learnwithiftekar.spring_boot_rest_api.repository.ProductRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class ProductService {
    private final ProductRepository productRepository;


    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    //get all the product
    public List<Product> getAllProduct(){
        return productRepository.findAll();
    }

    //get product by id
    public Optional<Product> getProductById(Long id){
        return productRepository.findById(id);
    }
    public List<Product>getProductByCategory(String categoryName){
        return productRepository.findProductByCategory(categoryName);
    }
    public List<Product>getProductByPriceLessThanEqual(Double price){
        return productRepository.findProuctByPriceLessThanEqual(price);
    }
    public List<Product>getProductByProductName(String name){
        return productRepository.findProductByNameContainingIgnoreCase(name);
    }



    public Product saveProduct(RequestDto product){
        Product newproduct=new Product();
        newproduct.setName(product.getName());
        newproduct.setDescription(product.getDescription());
        newproduct.setPrice(product.getPrice());
        newproduct.setCategory(product.getCategory());
        Product result=productRepository.save(newproduct);
        log.info("Product Saved {}",result);
        return result;
    }
    public void deleteProduct(Product product){
        productRepository.delete(product);
    }

}
