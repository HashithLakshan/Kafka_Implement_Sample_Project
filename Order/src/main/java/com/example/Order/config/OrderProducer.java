package com.example.Order.config;

import com.example.Order.events.EventKafka;
import com.example.Order.events.OrderPlacedEvent;
import com.example.Order.entity.Order;
import com.example.Order.events.StatusEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
public class OrderProducer {

    private final KafkaTemplate<String, EventKafka> kafkaTemplate;

    @Autowired
    public OrderProducer(KafkaTemplate<String, EventKafka> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }


    @Autowired
    private ObjectMapper objectMapper;


    public void sendOrderEvent(Order order) {
        // Parse productCode to Long safely (assume productCode is numeric string)
        Long itemId;
        try {
            itemId = Long.valueOf(order.getProductCode());
        } catch (NumberFormatException ex) {
            // fallback or rethrow; here we rethrow as IllegalArgumentException
            throw new IllegalArgumentException("productCode must be numeric string. Got: " + order.getProductCode(), ex);
        }

        OrderPlacedEvent event = new OrderPlacedEvent(
                order.getId(),   // orderId
                itemId,          // itemId
                order.getQuantity() == null ? 0 : order.getQuantity() // quantity
        );

        EventKafka orderWrapper = new EventKafka(
                objectMapper.writeValueAsString(event)
        );
        System.out.println(orderWrapper);
        kafkaTemplate.send("order-events", orderWrapper);
        System.out.println("Sent OrderPlacedEvent: " + event);
    }


    public void sendMessage() {
        kafkaTemplate.send("message",  null);

    }

    public void sendStatus(StatusEvent event) {
        EventKafka orderWrapper = new EventKafka(
                objectMapper.writeValueAsString(event));
        kafkaTemplate.send("send_status",  orderWrapper);

    }
}
