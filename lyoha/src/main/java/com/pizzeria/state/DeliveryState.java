package com.pizzeria.state;

import com.pizzeria.model.Order;


public class DeliveryState implements OrderState {
    @Override
    public void process(Order order) {
        System.out.println("🚗 Пицца в пути к адресу: " + order.getDeliveryAddress());
    }

    @Override
    public String getStatus() {
        return "DELIVERY";
    }
}
