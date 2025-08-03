package com.ecom.productcatalouge.Service;


import com.ecom.productcatalouge.model.Product;
import com.ecom.productcatalouge.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class ProductService {
    private final ProductRepository productRepository;


    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
public List<Product> getAllProducts(){
        return productRepository.findAll();
}

public List<Product> getProductByCategory(Long CategoryId){

        return productRepository.findByCategoryId(CategoryId);
}

}
