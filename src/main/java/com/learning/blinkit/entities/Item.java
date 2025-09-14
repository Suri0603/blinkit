package com.learning.blinkit.entities;

public final class Item {
    private final String itemId;
    private final String name;
    private final String metadata;

    public Item(String itemId, String name, String metadata) {
        this.itemId = itemId;
        this.name = name;
        this.metadata = metadata;
    }

    public String getItemId() { return itemId; }
    public String getName() { return name; }
    public String getMetadata() { return metadata; }

    @Override
    public String toString() {
        return "Item{" + itemId + "," + name + "}";
    }
}
