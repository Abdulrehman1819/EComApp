package com.example.SpringEcom.controller;

import com.example.SpringEcom.model.Product;
import com.example.SpringEcom.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpRange;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class ProductController {
    @Autowired
    private ProductService service;
@GetMapping("products")
    public ResponseEntity<List<Product>> getAllProducts(){
    System.out.println("Get All Products");
    return new ResponseEntity<>(service.getAllProducts(), HttpStatus.ACCEPTED);
}
    @GetMapping("product/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable int id) {

        Product product = service.getProductById(id);

        if (product != null) {
            return new ResponseEntity<>(product, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    @PostMapping("/product")
    public ResponseEntity<?> addProduct(@RequestPart Product product, @RequestPart MultipartFile imageFile){
        Product savedProduct= null;
        try {
            savedProduct = service.addProduct(product,imageFile);
            return new ResponseEntity<>(savedProduct,HttpStatus.CREATED);
        } catch (IOException e) {
            return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }
    @GetMapping("product/{productId}/image")
    public ResponseEntity<?>getImage(@PathVariable  int productId){
        System.out.println("Getting PRoduct ById");
    Product product=service.getProductById(productId);
    return new ResponseEntity<>(product.getImageData(),HttpStatus.OK);
    }
    @PutMapping("product/{id}")
    public ResponseEntity<?>updateProduct(@PathVariable int id,@RequestPart Product product, @RequestPart MultipartFile imageFile) throws IOException {
      Product updatedProduct= service.updateProduct( product,  imageFile);
        try {
            return new ResponseEntity<>("updated",HttpStatus.OK);
        }
        catch (Exception e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @DeleteMapping("/product/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable int id){
    Product p=service.getProductById(id);
    if(p!=null){
        service.deleteProduct(id);
        return new ResponseEntity<>("Deleted",HttpStatus.OK);

    }
    else{
        return new ResponseEntity<>("Not Found such product",HttpStatus.NOT_FOUND);
    }
    }
    @GetMapping("products/search")
    public ResponseEntity<List<Product>> searchProduct(@RequestParam String keyword){
        System.out.println("Searching Product By keyword");
    return new ResponseEntity<>(service.searchProduct(keyword),HttpStatus.OK);
    }
}
