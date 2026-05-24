package com.pizzeria.auth;

public enum UserRole {
    ADMIN("Администратор"),
    CUSTOMER("Пользователь");

    private final String description;

    UserRole(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
