package org.example.consumer.usecase;

import org.example.consumer.domain.model.Order;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ProcessOrderUseCase {
    private static final Logger log = LoggerFactory.getLogger(ProcessOrderUseCase.class);

    public void execute(Order order) {
        log.info("========================================");
        log.info("RECEIVED ORDER FOR PROCESSING:");
        log.info("Client ID: {}", order.getClientId());
        log.info("Total Items: {}", order.getItems().size());
        order.getItems().forEach(item -> 
            log.info("  -> Product: [{}], Qty: [{}], Price: [${}]", 
                item.getProductId(), item.getQuantity(), item.getUnitCost())
        );
        log.info("========================================");
    }
}
