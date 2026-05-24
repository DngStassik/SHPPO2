package com.pizzeria.model;

import java.util.ArrayList;
import java.util.List;


public class Order {
    private String orderId;
    private List<PizzaComponent> pizzas;
    private OrderStatus status;
    private double totalPrice;
    private String customerName;
    private String deliveryAddress;

    public Order(String orderId, String customerName, String deliveryAddress) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.deliveryAddress = deliveryAddress;
        this.pizzas = new ArrayList<>();
        this.status = OrderStatus.RECEIVED;
        this.totalPrice = 0;
    }

    public void addPizza(PizzaComponent pizza) {
        pizzas.add(pizza);
        double pizzaPrice = pizza.getPrice();
        
        if (pizzas.size() == 2) {
            pizzaPrice = pizzaPrice * 0.85;
        }
        
        totalPrice += pizzaPrice;
    }

    public String getOrderId() {
        return orderId;
    }

    public List<PizzaComponent> getPizzas() {
        return pizzas;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderId='" + orderId + '\'' +
                ", customerName='" + customerName + '\'' +
                ", status=" + status +
                ", totalPrice=" + totalPrice +
                ", pizzaCount=" + pizzas.size() +
                '}';
    }
}
