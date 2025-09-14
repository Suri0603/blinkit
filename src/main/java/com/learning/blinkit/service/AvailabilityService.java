package com.learning.blinkit.service;

import com.learning.blinkit.entities.Item;
import com.learning.blinkit.entities.Inventory;
import com.learning.blinkit.spi.InventoryRepository;
import com.learning.blinkit.spi.ItemRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// Provides available items (read optimized). High availability preferred.
public class AvailabilityService {
    private final ItemRepository itemRepo;
    private final InventoryRepository inventoryRepo;
    private final NearbyService nearbyService;

    public AvailabilityService(ItemRepository itemRepo, InventoryRepository inventoryRepo, NearbyService nearbyService) {
        this.itemRepo = itemRepo;
        this.inventoryRepo = inventoryRepo;
        this.nearbyService = nearbyService;
    }

    public List<Item> getAvailable(List<String> neededItems, double lat, double lon) {
        List<Item> result = new ArrayList<>();
        // naive scan of few items for demo
        for (String id : neededItems) {
            Optional<Inventory> inv = inventoryRepo.findByItemId(id);
            if (inv.isPresent() && inv.get().getCount() > 0) {
                itemRepo.findById(id).ifPresent(result::add);
            }
        }
        return nearbyService.rankNearbyItems(result, lat, lon);
    }
}
