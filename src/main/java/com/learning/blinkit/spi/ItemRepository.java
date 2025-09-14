package com.learning.blinkit.spi;

import com.learning.blinkit.entities.Item;
import java.util.Optional;

public interface ItemRepository {
    Optional<Item> findById(String itemId);
}
