package com.learning.blinkit.spi;

import com.learning.blinkit.entities.Inventory;
import java.util.Optional;

public interface InventoryRepository {
    Optional<Inventory> findByItemId(String itemId);
    boolean decrementIfAvailable(String itemId, int qty);
}
