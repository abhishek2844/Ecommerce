package com.ecommerce.app.product.service;

import com.ecommerce.app.common.exception.ResourceNotFoundException;
import com.ecommerce.app.product.dto.*;
import com.ecommerce.app.product.entity.Product;
import com.ecommerce.app.product.repository.ProductRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    // ADD PRODUCT (ADMIN)
    public ProductResponseDTO addProduct(ProductRequestDTO request) {

        log.info("Adding new product: {}", request.getName());

        Product product = Product.builder()
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .quantity(request.getQuantity())
                .build();

        Product saved = repository.save(product);

        log.info("Product saved successfully with id: {}", saved.getId());

        return mapToDTO(saved);
    }

    //  GET ALL PRODUCTS (USER)
    public List<ProductResponseDTO> getAllProducts() {

        log.info("Fetching all products");

        List<Product> products = repository.findAll();

        log.info("Total products fetched: {}", products.size());

        return products.stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // UPDATE PRODUCT
    public ProductResponseDTO updateProduct(Long id, ProductRequestDTO request) {

        log.info("Updating product with id: {}", id);

        Product product = repository.findById(id)
                .orElseThrow(() -> {
                    log.error("Product not found with id: {}", id);
                    return new ResourceNotFoundException("Product not found");
                });

        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setQuantity(request.getQuantity());

        Product saved = repository.save(product);

        log.info("Product updated successfully with id: {}", saved.getId());

        return mapToDTO(saved);
    }

    //  DELETE PRODUCT
    public void deleteProduct(Long id) {

        log.info("Deleting product with id: {}", id);

        Product product = repository.findById(id)
                .orElseThrow(() -> {
                    log.error("Product not found with id: {}", id);
                    return new ResourceNotFoundException("Product not found");
                });

        repository.delete(product);

        log.info("Product deleted successfully with id: {}", id);
    }

    //  GET PRODUCT BY ID
    public ProductResponseDTO getProductById(Long id) {

        log.info("Fetching product with id: {}", id);

        Product product = repository.findById(id)
                .orElseThrow(() -> {
                    log.error("Product not found with id: {}", id);
                    return new ResourceNotFoundException("Product not found with id: " + id);
                });

        return mapToDTO(product);
    }

    //MAPPER
    private ProductResponseDTO mapToDTO(Product p) {
        return ProductResponseDTO.builder()
                .id(p.getId())
                .name(p.getName())
                .description(p.getDescription())
                .price(p.getPrice())
                .quantity(p.getQuantity())
                .build();
    }
}