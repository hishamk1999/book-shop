package com.hishamkhaled.online_book_shop.order.enums;

import jakarta.persistence.EnumeratedValue;

public enum OrderStatus {

    PENDING("pending"),
    CONFIRMED("confirmed"),
    PROCESSING("processing"),
    SHIPPED("shipped"),
    DELIVERED("delivered"),
    CANCELLED("cancelled");

    @EnumeratedValue
    private final String databaseValue;

    OrderStatus(String databaseValue) {
        this.databaseValue = databaseValue;
    }
}
