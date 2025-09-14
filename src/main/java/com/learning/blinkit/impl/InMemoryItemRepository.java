package com.learning.blinkit.impl;

import com.learning.blinkit.entities.Item;
import com.learning.blinkit.spi.ItemRepository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryItemRepository implements ItemRepository {
    private final Map<String, Item> items = new ConcurrentHashMap<>();

    public InMemoryItemRepository() {
        // seed some items
        add(new Item("i1", "Milk", "dairy"));
        add(new Item("i2", "Bread", "baked"));
        add(new Item("i3", "Eggs", "dairy"));
    }

    public void add(Item i) { items.put(i.getItemId(), i); }

    @Override
    public Optional<Item> findById(String itemId) {
        return Optional.ofNullable(items.get(itemId));
    }
}
