package com.pizzeria.observer;

import com.pizzeria.model.Order;


public class CustomerNotifier implements OrderObserver {
    private String customerEmail;

    public CustomerNotifier(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    @Override
    public void update(Order order) {
        System.out.println("📧 Email отправлен на " + customerEmail);
        System.out.println("   Заказ " + order.getOrderId() + " - " + order.getStatus().getDescription());
    }
}
