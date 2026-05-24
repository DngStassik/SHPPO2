package com.pizzeria.observer;

import com.pizzeria.model.Order;


public class AnalyticsLogger implements OrderObserver {
    @Override
    public void update(Order order) {
        System.out.println("  Логирование для аналитики");
        System.out.println("   Заказ: " + order.getOrderId());
        System.out.println("   Статус: " + order.getStatus().getDescription());
        System.out.println("   Сумма: " + order.getTotalPrice() + " руб.");
        System.out.println("   Время: " + System.currentTimeMillis());
    }
}
