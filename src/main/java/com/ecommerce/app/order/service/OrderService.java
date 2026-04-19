package com.ecommerce.app.order.service;

import com.ecommerce.app.order.dto.OrderItemDTO;
import com.ecommerce.app.order.dto.OrderRequestDTO;
import com.ecommerce.app.order.entity.Order;
import com.ecommerce.app.order.entity.OrderItem;
import com.ecommerce.app.order.repository.OrderRepository;
import com.ecommerce.app.product.entity.Product;
import com.ecommerce.app.product.repository.ProductRepository;
import com.ecommerce.app.user.entity.User;
import com.ecommerce.app.user.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public OrderService(OrderRepository orderRepository,
                        ProductRepository productRepository,
                        UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    public Order createOrder(OrderRequestDTO request) {

        //  Step 1: Get logged-in user
        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Step 2: Create Order
        Order order = new Order();
        order.setUser(user);
        order.setCreatedAt(LocalDateTime.now());
        order.setStatus("CREATED");

        List<OrderItem> orderItems = new ArrayList<>();
        double totalAmount = 0;

        //  Step 3: Loop through items
        for (OrderItemDTO itemDTO : request.getItems()) {

            Product product = productRepository.findById(itemDTO.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            OrderItem item = new OrderItem();
            item.setProduct(product);
            item.setQuantity(itemDTO.getQuantity());
            item.setPrice(product.getPrice());

            item.setOrder(order);

            totalAmount += product.getPrice() * itemDTO.getQuantity();

            orderItems.add(item);
        }

        // Step 4: Finalize Order
        order.setItems(orderItems);
        order.setTotalAmount(totalAmount);

        //  Step 5: Save
        return orderRepository.save(order);
    }
}