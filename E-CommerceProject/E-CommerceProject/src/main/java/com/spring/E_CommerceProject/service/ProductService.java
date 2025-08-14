package com.spring.E_CommerceProject.service;

import com.spring.E_CommerceProject.model.Product;
import com.spring.E_CommerceProject.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repository ;

    public List<Product> getAllProducts() {
        return repository.findAll() ;
    }

    public Product getProductById(int id) {
        Product p=repository.findById(id).orElseThrow() ;
        System.out.println("stock Quanityyyy"+p.getStockQuantity());
    return p;
    }

    public Product addProduct(Product product, MultipartFile imageFile) throws IOException {
        product.setImageName(imageFile.getOriginalFilename());
        product.setImageType(imageFile.getContentType());
        product.setImageDate(imageFile.getBytes());
        return repository.save(product) ;
    }

    public Product updateProduct(int productId, Product product, MultipartFile imageFile) throws IOException {
        product.setImageDate(imageFile.getBytes());
        product.setImageName(imageFile.getOriginalFilename());
        product.setImageName(imageFile.getContentType());
        return repository.save(product);

    }
}
