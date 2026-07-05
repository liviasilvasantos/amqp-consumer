package org.example.consumer.adapter.in.messaging;

import org.example.consumer.domain.model.Order;
import org.example.consumer.domain.model.OrderItem;
import org.example.consumer.usecase.ProcessOrderUseCase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;

import java.util.List;
import java.util.UUID;

public class RabbitMQOrderConsumer {
    private static final Logger log = LoggerFactory.getLogger(RabbitMQOrderConsumer.class);
    
    private final ProcessOrderUseCase processOrderUseCase;

    public RabbitMQOrderConsumer(ProcessOrderUseCase processOrderUseCase) {
        this.processOrderUseCase = processOrderUseCase;
    }

    @RabbitListener(queues = "cobrar")
    public void consume(OrderMessage message) {
        log.info("Raw message received from queue 'cobrar': {}", message);
        try {
            // Map messaging DTO to domain model
            UUID clientUuid = UUID.fromString(message.clientId());
            List<OrderItem> items = message.items().stream()
                    .map(item -> new OrderItem(item.productId(), item.quantity(), item.unitCost()))
                    .toList();
            
            Order order = new Order(clientUuid, items);
            
            // Execute Business logic (UseCase)
            processOrderUseCase.execute(order);
        } catch (IllegalArgumentException e) {
            log.error("Invalid client ID UUID format or entity validation failed: {}", message, e);
        } catch (Exception e) {
            log.error("Failed to process order message", e);
        }
    }
}
