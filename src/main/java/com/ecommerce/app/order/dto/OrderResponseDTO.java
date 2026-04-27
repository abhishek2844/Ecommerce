package com.ecommerce.app.order.dto;

import com.ecommerce.app.order.entity.OrderStatus;
import lombok.*;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponseDTO {

    private Long id;
    private Double totalAmount;
    private OrderStatus status;
    private LocalDateTime createdAt;
}