package com.example.Inventory.service;

import com.example.Inventory.entity.Inventory;
import com.example.Inventory.events.EventKafka;
import com.example.Inventory.events.OrderPlacedEvent;
import com.example.Inventory.events.StatusEvent;
import com.example.Inventory.repository.InventoryRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
public class InventoryConsumer {

    private final InventoryRepository repo;

    public InventoryConsumer(InventoryRepository repo) {
        this.repo = repo;
    }

    @KafkaListener(topics = "order-events", groupId = "inventory-group")
    public void consumeOrder(EventKafka eventKafka ) {
        ObjectMapper mapper = new ObjectMapper();

        OrderPlacedEvent orderPlacedEvent = mapper.readValue(eventKafka.getPayload(), OrderPlacedEvent.class);
        // Use itemId (not orderId) to find the inventory item
        Long productCode = orderPlacedEvent.getItemId();

        Inventory item = repo.findById(productCode)
                .orElse(new Inventory(productCode, 0));

        // subtract quantity; ensure no null pointer
        int currentStock = item.getStock() == null ? 0 : item.getStock();
        int newStock = currentStock - orderPlacedEvent.getQuantity();
        item.setStock(newStock);

        repo.save(item);
        System.out.println("Updated inventory: " + item);
    }

    @KafkaListener(topics = "message", groupId = "inventory-group")
    public void messgeCheack() {

        System.out.println("Message come Success");
    }

    @KafkaListener(topics = "send_status", groupId = "inventory-group")
    public void statusSave(EventKafka events) {
        ObjectMapper mapper = new ObjectMapper();

        StatusEvent statusEvent = mapper.readValue(events.getPayload(), StatusEvent.class);
        System.out.println("Status come Success"+statusEvent );
        System.out.println("Message come Success");
    }
}
