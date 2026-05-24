package com.pizzeria.delivery;


public interface DeliveryStrategy {
    double calculateCost(double distance);
    String getDeliveryType();
    int getDeliveryTime(); 
}
