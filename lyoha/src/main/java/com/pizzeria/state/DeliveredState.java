package com.pizzeria.state;

import com.pizzeria.model.Order;


public class DeliveredState implements OrderState {
    @Override
    public void process(Order order) {
        System.out.println("🎉 Пицца доставлена! Спасибо за заказ!");
    }

    @Override
    public String getStatus() {
        return "DELIVERED";
    }
}
