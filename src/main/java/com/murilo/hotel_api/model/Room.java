package com.murilo.hotel_api.model;

import java.util.UUID;

public class Room {
    private String id;
    private Integer roomNumber;
    private boolean available;
    private Double price;

    public Room(Integer roomNumber, boolean available, Double price) {
        this.id = UUID.randomUUID().toString();
        this.roomNumber = roomNumber;
        this.available = available;
        this.price = price;
    }

    public Room() {}

    public String getId() {
        return id;
    }

    public Integer getRoomNumber() {
        return roomNumber;
    }

    public boolean isAvailable() {
        return available;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}
