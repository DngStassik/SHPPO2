package com.pizzeria.delivery;


public class ExpressDelivery implements DeliveryStrategy {
    private static final double COST_PER_KM = 60;

    @Override
    public double calculateCost(double distance) {
        return distance * COST_PER_KM + 100; 
    }

    @Override
    public String getDeliveryType() {
        return "Экспресс доставка";
    }

    @Override
    public int getDeliveryTime() {
        return 20;
    }
}
