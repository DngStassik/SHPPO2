package com.pizzeria;

import com.pizzeria.model.Order;
import com.pizzeria.model.OrderStatus;
import com.pizzeria.observer.OrderObserver;
import com.pizzeria.observer.CustomerNotifier;
import com.pizzeria.observer.DispatcherNotifier;
import com.pizzeria.observer.AnalyticsLogger;
import java.util.*;


public class PizzaOrderSystem {
    private List<Order> orders;
    private Map<String, List<OrderObserver>> orderObservers;

    public PizzaOrderSystem() {
        this.orders = new ArrayList<>();
        this.orderObservers = new HashMap<>();
    }

    public void placeOrder(Order order) {
        orders.add(order);
        System.out.println("\n📋 Новый заказ #" + order.getOrderId() + " от " + order.getCustomerName());
        notifyObservers(order);
    }

    public void registerObserver(String orderId, OrderObserver observer) {
        orderObservers.computeIfAbsent(orderId, k -> new ArrayList<>()).add(observer);
    }

    public void unregisterObserver(String orderId, OrderObserver observer) {
        List<OrderObserver> observers = orderObservers.get(orderId);
        if (observers != null) {
            observers.remove(observer);
        }
    }

    public void notifyObservers(Order order) {
        List<OrderObserver> observers = orderObservers.get(order.getOrderId());
        if (observers != null) {
            for (OrderObserver observer : observers) {
                observer.update(order);
            }
        }
    }

    public void updateOrderStatus(String orderId, OrderStatus newStatus) {
        Order order = findOrderById(orderId);
        if (order != null) {
            order.setStatus(newStatus);
            System.out.println("\n🔄 Статус заказа #" + orderId + " обновлен на: " + newStatus.getDescription());
            notifyObservers(order);
        }
    }

    public Order findOrderById(String orderId) {
        return orders.stream()
                .filter(o -> o.getOrderId().equals(orderId))
                .findFirst()
                .orElse(null);
    }

    public void displayAllOrders() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("📦 ВСЕ ЗАКАЗЫ:");
        System.out.println("=".repeat(60));
        for (Order order : orders) {
            System.out.println(order);
        }
        System.out.println("=".repeat(60));
    }

    public List<Order> getOrders() {
        return orders;
    }
}
