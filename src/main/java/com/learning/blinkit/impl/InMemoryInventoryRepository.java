package com.learning.blinkit.impl;

import com.learning.blinkit.entities.Inventory;
import com.learning.blinkit.spi.InventoryRepository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryInventoryRepository implements InventoryRepository {
    private final Map<String, Inventory> store = new ConcurrentHashMap<>();

    public InMemoryInventoryRepository() {
        store.put("i1", new Inventory("i1", 10, "DC-1"));
        store.put("i2", new Inventory("i2", 5, "DC-2"));
        store.put("i3", new Inventory("i3", 0, "DC-1")); // out of stock
    }

    @Override
    public Optional<Inventory> findByItemId(String itemId) {
        return Optional.ofNullable(store.get(itemId));
    }

    @Override
    public boolean decrementIfAvailable(String itemId, int qty) {
        Inventory inv = store.get(itemId);
        if (inv == null) return false;
        synchronized(inv) {
            if (inv.getCount() >= qty) {
                inv.setCount(inv.getCount() - qty);
                return true;
            } else {
                return false;
            }
        }
    }
}
