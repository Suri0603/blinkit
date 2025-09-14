package com.learning.blinkit.service;

import com.learning.blinkit.entities.Order;
import com.learning.blinkit.spi.InventoryRepository;
import com.learning.blinkit.spi.OrderRepository;
import com.learning.blinkit.spi.PaymentGateway;

import java.util.List;
import java.util.UUID;

// OrderService follows SOLID: depends on abstractions (DIP) and has single responsibility.
public class OrderService {
    private final InventoryRepository inventoryRepo;
    private final OrderRepository orderRepo;
    private final PaymentGateway paymentGateway;

    public OrderService(InventoryRepository inventoryRepo, OrderRepository orderRepo, PaymentGateway paymentGateway) {
        this.inventoryRepo = inventoryRepo;
        this.orderRepo = orderRepo;
        this.paymentGateway = paymentGateway;
    }

    // Place order: checks inventory, reserves (decrements) atomically, charges payment and saves order.
    public Order placeOrder(String userId, List<String> itemIds, double amount) {
        String orderId = UUID.randomUUID().toString();
        Order order = new Order(orderId, userId, itemIds);
        order.setStatus(Order.Status.PAYMENT_PENDING);
        orderRepo.save(order);

        // Reserve inventory
        for (String itemId : itemIds) {
            boolean ok = inventoryRepo.decrementIfAvailable(itemId, 1);
            if (!ok) {
                order.setStatus(Order.Status.FAILED);
                orderRepo.save(order);
                System.out.println("[Order] inventory not available for " + itemId);
                return order;
            }
        }

        // Charge payment (external)
        boolean charged = paymentGateway.charge(userId, amount);
        if (!charged) {
            order.setStatus(Order.Status.FAILED);
            orderRepo.save(order);
            System.out.println("[Order] payment failed for " + orderId);
            return order;
        }

        order.setStatus(Order.Status.CONFIRMED);
        orderRepo.save(order);
        System.out.println("[Order] confirmed " + orderId);
        return order;
    }
}
