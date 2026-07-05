package org.example.consumer.adapter.in.messaging;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public record OrderMessage(
    @JsonProperty("clientId") String clientId,
    @JsonProperty("items") List<OrderItemMessage> items
) {}
