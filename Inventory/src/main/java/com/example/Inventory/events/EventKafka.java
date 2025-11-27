package com.example.Inventory.events;

public class EventKafka {
    private String payload;

    public EventKafka() {
    }

    public EventKafka(String payload) {
        this.payload = payload;
    }

    public String getPayload() {
        return payload;
    }

    public void setPayload(String payload) {
        this.payload = payload;
    }
}
