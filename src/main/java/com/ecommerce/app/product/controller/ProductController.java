package com.ecommerce.app.product.controller;

import com.ecommerce.app.common.api.ApiError;
import com.ecommerce.app.common.api.ApiResponse;
import com.ecommerce.app.common.exception.ResourceNotFoundException;
import com.ecommerce.app.product.dto.*;
import com.ecommerce.app.product.service.ProductService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // ADMIN ONLY
    @PostMapping
    public ResponseEntity<ApiResponse<ProductResponseDTO>> addProduct(
            @RequestBody ProductRequestDTO request) {
        log.info("API called: Add Product - {}", request.getName());

        ProductResponseDTO response = service.addProduct(request);

        return ResponseEntity.ok(
                ApiResponse.<ProductResponseDTO>builder()
                        .message("Product added successfully")
                        .data(response)
                        .build()
        );
    }

    // UPDATE API
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductResponseDTO>> updateProduct(
            @PathVariable Long id, @RequestBody ProductRequestDTO request){
        ProductResponseDTO response = service.updateProduct(id, request);
        return ResponseEntity.ok(
                ApiResponse.<ProductResponseDTO>builder()
                        .message("Product updated Successfully")
                        .data(response)
                        .build()
        );
    }

    // DELETE API
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteProduct(@PathVariable Long id){
        service.deleteProduct(id);
        return ResponseEntity.ok(
                ApiResponse.<String>builder()
                        .message("Product deleted successfully")
                        .data("Deleted")
                        .build()
        );
    }



    // USER + ADMIN
    @GetMapping
    public ResponseEntity<ApiResponse<List<ProductResponseDTO>>> getAllProducts() {
        log.info("API called: Get All Products");

        List<ProductResponseDTO> products = service.getAllProducts();

        return ResponseEntity.ok(
                ApiResponse.<List<ProductResponseDTO>>builder()
                        .message("Products fetched successfully")
                        .data(products)
                        .build()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductResponseDTO>> getProductById(@PathVariable Long id){
        ProductResponseDTO response = service.getProductById(id);
        return ResponseEntity.ok(

                ApiResponse.<ProductResponseDTO>builder()
                        .message("Product fetched successfully")
                        .data(response)
                        .build()
        );

    }
}