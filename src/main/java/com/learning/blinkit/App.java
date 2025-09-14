package com.learning.blinkit;

import com.learning.blinkit.impl.*;
import com.learning.blinkit.impl.InMemoryInventoryRepository;
import com.learning.blinkit.impl.InMemoryItemRepository;
import com.learning.blinkit.impl.InMemoryOrderRepository;
import com.learning.blinkit.impl.SimplePaymentGateway;
import com.learning.blinkit.service.AvailabilityService;
import com.learning.blinkit.service.NearbyService;
import com.learning.blinkit.service.OrderService;

import java.util.List;

public class App {
    public static void main(String[] args) {
        var itemRepo = new InMemoryItemRepository();
        var inventoryRepo = new InMemoryInventoryRepository();
        var orderRepo = new InMemoryOrderRepository();
        var payment = new SimplePaymentGateway();
        var nearby = new NearbyService();

        var availability = new AvailabilityService(itemRepo, inventoryRepo, nearby);
        var orderService = new OrderService(inventoryRepo, orderRepo, payment);

        // list available items near lat/lon
        var available = availability.getAvailable(List.of(new String[]{"i1", "i2", "i3"}), 12.97, 77.59);
        System.out.println("Available items: " + available);

        // place order
        var order = orderService.placeOrder("user-1", List.of("i1","i2"), 150.0);
        System.out.println("Order result: " + order);

        // show inventory after order
        inventoryRepo.findByItemId("i1").ifPresent(i -> System.out.println("i1 now: " + i.getCount()));
        inventoryRepo.findByItemId("i2").ifPresent(i -> System.out.println("i2 now: " + i.getCount()));

    }
}
