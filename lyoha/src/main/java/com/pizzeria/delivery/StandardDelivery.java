package com.pizzeria.delivery;


public class StandardDelivery implements DeliveryStrategy {
    private static final double COST_PER_KM = 30;

    @Override
    public double calculateCost(double distance) {
        return distance * COST_PER_KM;
    }

    @Override
    public String getDeliveryType() {
        return "Стандартная доставка";
    }

    @Override
    public int getDeliveryTime() {
        return 45;
    }
}
