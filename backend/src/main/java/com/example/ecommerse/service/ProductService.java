package com.example.ecommerse.service;

import com.example.ecommerse.dto.ProductRequest;
import com.example.ecommerse.exception.NotFoundException;
import com.example.ecommerse.model.Product;
import com.example.ecommerse.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getProduct(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() ->
                        new NotFoundException("Product not found: " + id));
    }

    public Product createProduct(ProductRequest request) {

        Product product = new Product(
                null,
                request.name(),
                request.description(),
                request.category(),
                request.price(),
                request.stock()
        );

        return productRepository.save(product);
    }

    public void reduceStock(Long productId, int quantity) {

        Product product = getProduct(productId);

        product.setStock(product.getStock() - quantity);

        productRepository.save(product);
    }
}
