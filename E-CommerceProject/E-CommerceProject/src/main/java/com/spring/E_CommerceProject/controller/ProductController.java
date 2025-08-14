package com.spring.E_CommerceProject.controller;


import com.spring.E_CommerceProject.model.Product;
import com.spring.E_CommerceProject.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin("*")
@RequestMapping("/api")
public class ProductController {

    @Autowired
    private ProductService service ;

    @RequestMapping("/")
    public String greet (){
        return "Welcome To E-Commerce Web Application" ;
    }

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts (){
        System.out.println(service.getAllProducts());
        return  ResponseEntity.ok(service.getAllProducts());
    }

    @GetMapping("/product/{id}")
    public ResponseEntity<Product> getProduct (@PathVariable int id){
        Product product = service.getProductById(id) ;
        if ( product != null ) {
            return new ResponseEntity<>(product, HttpStatus.OK);
        }
        else {
            return new ResponseEntity<>(product, HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping("/product")
    public ResponseEntity<?> addProduct (@RequestPart Product product , @RequestPart MultipartFile imageFile){
        try{
            System.out.println(product);
            Product product1 = service.addProduct( product , imageFile);
            return new ResponseEntity<>(product1,HttpStatus.CREATED) ;
        }catch (Exception e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR) ;
        }

    }

    @GetMapping("/product/{productId}/image")
    public ResponseEntity<byte []> getImageByProductId (@PathVariable int productId){
        Product product = service.getProductById(productId) ;
        byte [] imageFile = product.getImageDate() ;

        return  ResponseEntity.ok().
                contentType(MediaType.valueOf(product.getImageType()))
                .body(imageFile);
    }

    @PutMapping("/product/{id}")
    public ResponseEntity<String> updateProduct (@PathVariable int productId ,@RequestPart Product product , @RequestPart MultipartFile imageFile) throws IOException {
        Product product1 = service.updateProduct( productId , product , imageFile ) ;
        if ( product1 != null ){
            return new ResponseEntity<>("Updated",HttpStatus.OK) ;
        }else {
            return new ResponseEntity<>("Failed To Update",HttpStatus.BAD_REQUEST) ;
        }
    }


}
