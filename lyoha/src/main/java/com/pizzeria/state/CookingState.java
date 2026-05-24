package com.pizzeria.state;

import com.pizzeria.model.Order;


public class CookingState implements OrderState {
    @Override
    public void process(Order order) {
        System.out.println(" Пицца готовится... Ориентировочно " + (10 + Math.random() * 15) + " минут");
    }

    @Override
    public String getStatus() {
        return "COOKING";
    }
}
