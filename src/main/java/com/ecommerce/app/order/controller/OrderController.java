package com.ecommerce.app.order.controller;


import com.ecommerce.app.common.api.ApiResponse;
import com.ecommerce.app.order.dto.OrderRequestDTO;
import com.ecommerce.app.order.dto.OrderResponseDTO;
import com.ecommerce.app.order.entity.Order;
import com.ecommerce.app.order.entity.OrderStatus;
import com.ecommerce.app.order.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<OrderResponseDTO>> createOrder(@RequestBody OrderRequestDTO request) {

        OrderResponseDTO order = orderService.createOrder(request);

        return ResponseEntity.ok(
                ApiResponse.<OrderResponseDTO>builder()
                        .message("Order Placed Successfully")
                        .data(order)
                        .build()
        );
    }
        //  GET MY ORDERS
        @GetMapping("/my")
        public ResponseEntity<ApiResponse<List<OrderResponseDTO>>> getMyOrders() {

            List<OrderResponseDTO> orders = orderService.getMyOrders();

            return ResponseEntity.ok(
                    ApiResponse.<List<OrderResponseDTO>>builder()
                            .message("Orders fetched successfully")
                            .data(orders)
                            .build()
            );
        }


    // UPDATE ORDER STATUS (ADMIN)
    @PutMapping("/{id}/status")
    public ResponseEntity<ApiResponse<OrderResponseDTO>> updateOrderStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        OrderResponseDTO updated = orderService.updateOrderStatus(id, status);

        return ResponseEntity.ok(
                ApiResponse.<OrderResponseDTO>builder()
                        .message("Order status updated successfully")
                        .data(updated)
                        .build()
        );
    }

}
