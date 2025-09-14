package com.learning.blinkit.service;

import com.learning.blinkit.entities.Item;

import java.util.List;
import java.util.stream.Collectors;

// Small service to simulate nearby DC lookup and availability ranking.
public class NearbyService {
    // In real world this would call geo service and inventory DB.
    public List<Item> rankNearbyItems(List<Item> items, double lat, double lon) {
        // return same list; pretend it's ranked by distance or time (10 minutes in our case)
        return items.stream().limit(10).collect(Collectors.toList());
    }
}
