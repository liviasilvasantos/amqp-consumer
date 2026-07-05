package org.example.consumer.adapter.in.messaging;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;

public record OrderItemMessage(
    @JsonProperty("productId") String productId,
    @JsonProperty("quantity") int quantity,
    @JsonProperty("unit-cost") BigDecimal unitCost
) {}
