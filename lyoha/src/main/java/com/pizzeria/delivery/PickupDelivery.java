package com.pizzeria.delivery;


public class PickupDelivery implements DeliveryStrategy {
    @Override
    public double calculateCost(double distance) {
        return 0;
    }

    @Override
    public String getDeliveryType() {
        return "Самовывоз";
    }

    @Override
    public int getDeliveryTime() {
        return 15;
    }
}
