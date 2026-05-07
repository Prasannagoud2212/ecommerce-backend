package com.ecommerce.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import com.ecommerce.model.Product;
import com.ecommerce.repository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    // SAVE PRODUCT
    public Product saveProduct(
            Product product) {

        return productRepository.save(product);
    }

    // GET ALL PRODUCTS
    public List<Product> getAllProducts() {

        return productRepository.findAll();
    }

    // GET PRODUCT BY ID
    public Product getProductById(
            Long id) {

        return productRepository.findById(id)
                .orElseThrow();
    }

    // DELETE PRODUCT
    public void deleteProduct(
            Long id) {

        productRepository.deleteById(id);
    }

    // SEARCH PRODUCTS
    public Page<Product> searchProducts(
            String keyword,
            int page,
            int size) {

        Pageable pageable =
                PageRequest.of(page, size);

        return productRepository
                .findByNameContainingIgnoreCase(
                        keyword,
                        pageable);
    }

    // FILTER PRODUCTS BY CATEGORY
    public Page<Product> getProductsByCategory(
            Long categoryId,
            int page,
            int size) {

        Pageable pageable =
                PageRequest.of(page, size);

        return productRepository
                .findByCategoryId(
                        categoryId,
                        pageable);
    }
}