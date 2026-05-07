package com.ecommerce.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ecommerce.model.Product;
import com.ecommerce.service.ProductService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    // CREATE PRODUCT
    @PostMapping
    public ResponseEntity<Product> saveProduct(
            @Valid @RequestBody Product product) {

        return ResponseEntity.ok(
                productService.saveProduct(product));
    }

    // GET ALL PRODUCTS
    @GetMapping
    public ResponseEntity<List<Product>>
    getAllProducts() {

        return ResponseEntity.ok(
                productService.getAllProducts());
    }

    // GET PRODUCT BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Product>
    getProduct(@PathVariable Long id) {

        return ResponseEntity.ok(
                productService.getProductById(id));
    }

    // UPDATE PRODUCT
    @PutMapping("/{id}")
    public ResponseEntity<Product>
    updateProduct(

            @PathVariable Long id,

            @Valid @RequestBody Product product) {

        Product existingProduct =
                productService.getProductById(id);

        existingProduct.setName(
                product.getName());

        existingProduct.setDescription(
                product.getDescription());

        existingProduct.setPrice(
                product.getPrice());

        existingProduct.setStockQuantity(
                product.getStockQuantity());

        existingProduct.setCategory(
                product.getCategory());

        Product updatedProduct =
                productService.saveProduct(
                        existingProduct);

        return ResponseEntity.ok(
                updatedProduct);
    }

    // DELETE PRODUCT
    @DeleteMapping("/{id}")
    public ResponseEntity<String>
    deleteProduct(
            @PathVariable Long id) {

        productService.deleteProduct(id);

        return ResponseEntity.ok(
                "Product Deleted Successfully");
    }

    // SEARCH PRODUCTS
    @GetMapping("/search")
    public ResponseEntity<Page<Product>>
    searchProducts(

            @RequestParam String keyword,

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "5")
            int size) {

        return ResponseEntity.ok(
                productService.searchProducts(
                        keyword,
                        page,
                        size));
    }

    // FILTER PRODUCTS BY CATEGORY
    @GetMapping("/category/{id}")
    public ResponseEntity<Page<Product>>
    getProductsByCategory(

            @PathVariable Long id,

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "5")
            int size) {

        return ResponseEntity.ok(
                productService.getProductsByCategory(
                        id,
                        page,
                        size));
    }
}