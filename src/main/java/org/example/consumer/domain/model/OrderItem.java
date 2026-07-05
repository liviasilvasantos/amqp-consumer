package org.example.consumer.domain.model;

import java.math.BigDecimal;

public class OrderItem {
    private final String productId;
    private final int quantity;
    private final BigDecimal unitCost;

    public OrderItem(String productId, int quantity, BigDecimal unitCost) {
        if (productId == null || productId.isBlank()) {
            throw new IllegalArgumentException("Product ID cannot be null or empty");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }
        if (unitCost == null || unitCost.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Unit cost must be non-negative");
        }
        this.productId = productId;
        this.quantity = quantity;
        this.unitCost = unitCost;
    }

    public String getProductId() {
        return productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal getUnitCost() {
        return unitCost;
    }
}
