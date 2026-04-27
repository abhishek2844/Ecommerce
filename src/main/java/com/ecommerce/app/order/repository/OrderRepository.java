package com.ecommerce.app.order.repository;

import com.ecommerce.app.order.entity.Order;
import com.ecommerce.app.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository  extends JpaRepository<Order, Long> {

    List<Order> findByUser(User user);
}
