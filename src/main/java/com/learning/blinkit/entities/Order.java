package com.learning.blinkit.entities;

import java.time.Instant;
import java.util.List;

public final class Order {
    public enum Status { CREATED, PAYMENT_PENDING, CONFIRMED, FAILED }

    private final String orderId;
    private final String userId;
    private final List<String> itemIds;
    private final Instant createdAt;
    private Status status;

    public Order(String orderId, String userId, List<String> itemIds) {
        this.orderId = orderId;
        this.userId = userId;
        this.itemIds = itemIds;
        this.createdAt = Instant.now();
        this.status = Status.CREATED;
    }

    public String getOrderId() { return orderId; }
    public String getUserId() { return userId; }
    public List<String> getItemIds() { return itemIds; }
    public Instant getCreatedAt() { return createdAt; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    @Override
    public String toString() {
        return "Order{" + orderId + "," + userId + "," + status + "}";
    }
}
