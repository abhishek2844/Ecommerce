package com.ecommerce.app.product.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class ProductResponseDTO {

    private Long id;
    private String name;
    private String description;
    private double price;
    private int quantity;
}
