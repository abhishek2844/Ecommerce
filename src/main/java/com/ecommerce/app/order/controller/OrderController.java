package com.ecommerce.app.order.controller;


import com.ecommerce.app.common.api.ApiResponse;
import com.ecommerce.app.order.dto.OrderRequestDTO;
import com.ecommerce.app.order.entity.Order;
import com.ecommerce.app.order.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Order>> createOrder(@RequestBody OrderRequestDTO request){

        Order order = orderService.createOrder(request);

        return ResponseEntity.ok(
                ApiResponse.<Order>builder()
                        .message("Order Placed Successfully")
                        .data(order)
                        .build()

        );

    }
}
