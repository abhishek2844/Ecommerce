package com.ecommerce.app.product.service;

import com.ecommerce.app.product.dto.*;
import com.ecommerce.app.product.entity.Product;
import com.ecommerce.app.product.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    // ADD PRODUCT (ADMIN)
    public ProductResponseDTO addProduct(ProductRequestDTO request) {

        Product product = Product.builder()
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .quantity(request.getQuantity())
                .build();

        Product saved = repository.save(product);

        return mapToDTO(saved);
    }

    // GET ALL PRODUCTS (USER)
    public List<ProductResponseDTO> getAllProducts() {
        return repository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // UPDATE PRODUCTS
    public ProductResponseDTO updateProduct(Long id, ProductRequestDTO request){
        Product product = repository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setQuantity(request.getQuantity());

        Product saved = repository.save(product);
        return mapToDTO(saved);
    }

    // DELETE Product
    public void deleteProduct(Long id){
        Product product = repository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
        repository.delete(product);

    }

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