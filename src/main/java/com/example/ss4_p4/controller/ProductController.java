package com.example.ss4_p4.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    static class Product {

        private String productId;
        private String name;
        private double price;

        public Product() {
        }

        public Product(String productId, String name, double price) {
            this.productId = productId;
            this.name = name;
            this.price = price;
        }

        // Getter
        public String getProductId() {
            return productId;
        }

        public String getName() {
            return name;
        }

        public double getPrice() {
            return price;
        }

        // Setter
        public void setProductId(String productId) {
            this.productId = productId;
        }

        public void setName(String name) {
            this.name = name;
        }

        public void setPrice(double price) {
            this.price = price;
        }
    }

    private List<Product> products = new ArrayList<>();

    public ProductController() {
        products.add(new Product("P001", "Laptop", 1200));
        products.add(new Product("P002", "Mouse", 25));
    }

    // PUT - cập nhật sản phẩm
    @PutMapping("/{productId}")
    public ResponseEntity<?> updateProduct(
            @PathVariable String productId,
            @RequestBody Product updatedProduct) {

        for (Product p : products) {

            if (p.getProductId().equals(productId)) {

                p.setName(updatedProduct.getName());
                p.setPrice(updatedProduct.getPrice());

                return ResponseEntity.ok(p);
            }
        }

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Product not found with ID: " + productId);
    }

    // DELETE - xóa sản phẩm
    @DeleteMapping("/{productId}")
    public ResponseEntity<String> deleteProduct(
            @PathVariable String productId) {

        for (Product p : products) {

            if (p.getProductId().equals(productId)) {

                products.remove(p);

                return ResponseEntity.ok(
                        "Deleted product with ID: " + productId);
            }
        }

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Product not found with ID: " + productId);
    }
}