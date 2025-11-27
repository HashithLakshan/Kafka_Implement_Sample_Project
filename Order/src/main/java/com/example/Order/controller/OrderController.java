package com.example.Order.controller;

import com.example.Order.config.OrderProducer;
import com.example.Order.entity.Order;
import com.example.Order.events.StatusEvent;
import com.example.Order.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderRepository repo;
    private final OrderProducer producer;

    @Autowired
    public OrderController(OrderRepository repo, OrderProducer producer) {
        this.repo = repo;
        this.producer = producer;
    }

    @PostMapping
    public Order createOrder(@RequestBody Order order) {
        Order saved = repo.save(order);
        // ensure id is present for event (if id is generated after save)
        producer.sendOrderEvent(saved);
        return saved;
    }

    @PostMapping("ll")
    public String createOrders() {
        // ensure id is present for event (if id is generated after save)
        producer.sendMessage();
        return "ok";
    }
    @PostMapping("lssl")
    public String senStatus(@RequestBody StatusEvent event) {
        // ensure id is present for event (if id is generated after save)
        producer.sendStatus(event);
        return "ok";
    }

}
