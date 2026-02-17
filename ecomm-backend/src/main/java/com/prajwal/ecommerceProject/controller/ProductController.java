package com.prajwal.ecommerceProject.controller;

import com.prajwal.ecommerceProject.model.Product;
import com.prajwal.ecommerceProject.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class ProductController {

    private final ProductService productService;
    @Autowired
    public ProductController(ProductService productService){
        this.productService = productService;
    }
    @GetMapping("/product")
    public ResponseEntity<List<Product>> getProduct(){
        return new ResponseEntity<>(productService.getProduct(), HttpStatus.OK) ;
    }
    @GetMapping("/product/{id}")
    public ResponseEntity<Product> getById(@PathVariable int id){

        Optional<Product> product = productService.getById(id);
        if(product.isEmpty())
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        else
            return new ResponseEntity<>(product.get(), HttpStatus.OK);
    }

    @PostMapping("/product")
    public void addProduct(@RequestBody Product product){
        productService.addProduct(product);
    }
    @PutMapping("/product")
    public void updateProduct(@RequestBody Product product){
        productService.updateProduct(product);
    }
    @DeleteMapping("/product/{id}")
    public void deleteById(@PathVariable int id){
        productService.deleteById(id);
    }

}
