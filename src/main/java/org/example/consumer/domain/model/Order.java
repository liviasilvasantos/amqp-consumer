package org.example.consumer.domain.model;

import java.util.List;
import java.util.UUID;

public class Order {
    private final UUID clientId;
    private final List<OrderItem> items;

    public Order(UUID clientId, List<OrderItem> items) {
        if (clientId == null) {
            throw new IllegalArgumentException("Client ID cannot be null");
        }
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Order must have at least one item");
        }
        this.clientId = clientId;
        this.items = List.copyOf(items);
    }

    public UUID getClientId() {
        return clientId;
    }

    public List<OrderItem> getItems() {
        return items;
    }
}
