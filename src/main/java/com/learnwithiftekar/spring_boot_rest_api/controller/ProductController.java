package com.learnwithiftekar.spring_boot_rest_api.controller;

import com.learnwithiftekar.spring_boot_rest_api.dto.RequestDto;
import com.learnwithiftekar.spring_boot_rest_api.model.Product;
import com.learnwithiftekar.spring_boot_rest_api.services.ProductService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/products")
@Slf4j
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProduct();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        Product product = productService.getProductById(id)
                .orElseThrow(
                        () -> new RuntimeException("Product Not Found")
                );
        return ResponseEntity.ok(product);
    }

    @GetMapping("/category/{categeoryName}")
    public ResponseEntity<List<Product>> getProductByCategory(
            @PathVariable String categoryName
    ) {
        return ResponseEntity.ok(productService.getProductByCategory(categoryName));

    }

    @GetMapping("/price/{maxprice}")
    public ResponseEntity<List<Product>> getProductByMaxPrice(
            @PathVariable Double maxPrice) {
        return ResponseEntity.ok(
                productService.getProductByPriceLessThanEqual(maxPrice)
        );
    }

    @GetMapping("/search")
    public ResponseEntity<List<Product>> searchProduct(@RequestParam String name) {
        return ResponseEntity.ok(
                productService.getProductByProductName(name)
        );
    }

    //add new product
    @PostMapping("/save")
    public Product createProduct(@RequestBody RequestDto product){
        System.out.println("Received Products"+product);

    Product newProduct = productService.saveProduct(product);
    log.info("Product in Controller {}",newProduct);
    return newProduct;
}

   @PutMapping("/{id}")
    public  ResponseEntity<Product>updateProduct(
            @PathVariable Long id,
            @RequestBody Product product
   ) {
       Product productToUpdate = productService.getProductById(id)
               .orElseThrow(
                       () -> new RuntimeException("Product Not Found")
               );


       //Update Product Field
       productToUpdate.setName(product.getName());
       productToUpdate.setDescription(product.getDescription());
       productToUpdate.setPrice(product.getPrice());
       productToUpdate.setCategory(product.getCategory());


      // Product updatedProduct = productService.saveProduct(productToUpdate);
       return new ResponseEntity<>(new Product(), HttpStatus.OK);

   }

      //Delete Product
      @DeleteMapping("/{id}")

      public ResponseEntity<?> deleteProduct(@PathVariable Long id){
           Product productToDelete = productService.getProductById(id)
                   .orElseThrow(
                           () -> new RuntimeException("Product Not Found")
                   );
           productService.deleteProduct(productToDelete);

           return ResponseEntity.ok("Product Deleted");


       }




}
