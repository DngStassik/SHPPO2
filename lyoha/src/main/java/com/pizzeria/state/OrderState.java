package com.pizzeria.state;

import com.pizzeria.model.Order;


public interface OrderState {
    void process(Order order);
    String getStatus();
}
