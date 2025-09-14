package com.learning.blinkit.entities;

public final class Inventory {
    private final String itemId;
    private int count;
    private final String dc; // distribution center

    public Inventory(String itemId, int count, String dc) {
        this.itemId = itemId;
        this.count = count;
        this.dc = dc;
    }

    public synchronized int getCount() { return count; }
    public synchronized void setCount(int count) { this.count = count; }
    public String getDc() { return dc; }
}
