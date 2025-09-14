package com.learning.blinkit.spi;

import com.learning.blinkit.entities.Order;
import java.util.Optional;

public interface OrderRepository {
    void save(Order order);
    Optional<Order> findById(String orderId);
}
