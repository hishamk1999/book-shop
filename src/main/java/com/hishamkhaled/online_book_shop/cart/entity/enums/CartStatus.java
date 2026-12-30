package com.hishamkhaled.online_book_shop.cart.entity.enums;

import jakarta.persistence.EnumeratedValue;

public enum CartStatus {

    ACTIVE("active"),
    ABANDONED("abandoned"),
    CONVERTED("converted"),
    EXPIRED("expired"),
    MERGED("merged");

    @EnumeratedValue
    private final String databaseValue;

    CartStatus(String databaseValue) {
        this.databaseValue = databaseValue;
    }
}
