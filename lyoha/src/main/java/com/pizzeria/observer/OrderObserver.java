package com.pizzeria.observer;

import com.pizzeria.model.Order;


public interface OrderObserver {
    void update(Order order);
}
