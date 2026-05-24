package com.pizzeria.model;


public enum OrderStatus {
    RECEIVED("Принят"),
    COOKING("Готовится"),
    READY("Готов"),
    DELIVERY("В доставке"),
    DELIVERED("Доставлен"),
    CANCELLED("Отменен");

    private final String description;

    OrderStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
