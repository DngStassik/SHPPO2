package com.pizzeria.state;

import com.pizzeria.model.Order;


public class ReadyState implements OrderState {
    @Override
    public void process(Order order) {
        System.out.println("Пицца готова! Ожидание курьера...");
    }

    @Override
    public String getStatus() {
        return "READY";
    }
}
