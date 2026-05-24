package com.pizzeria.state;

import com.pizzeria.model.Order;


public class ReceivedState implements OrderState {
    @Override
    public void process(Order order) {
        System.out.println("Заказ принят, отправляем на кухню...");
    }

    @Override
    public String getStatus() {
        return "RECEIVED";
    }
}
