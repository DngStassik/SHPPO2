package com.pizzeria.observer;

import com.pizzeria.model.Order;


public class DispatcherNotifier implements OrderObserver {
    @Override
    public void update(Order order) {
        System.out.println("📞 Уведомление диспетчеру");
        System.out.println("   Заказ " + order.getOrderId() + " - " + order.getStatus().getDescription());
        System.out.println("   Адрес доставки: " + order.getDeliveryAddress());
    }
}
