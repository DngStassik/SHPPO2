package com.pizzeria.singleton;

public class DiscountSystem {
    private static volatile DiscountSystem instance;
    private double loyaltyDiscount;
    private double bulkDiscount;
    private double seasonalDiscount;

    private DiscountSystem() {
        this.loyaltyDiscount = 10;
        this.bulkDiscount = 5;
        this.seasonalDiscount = 0;
    }

    public static DiscountSystem getInstance() {
        if (instance == null) {
            synchronized (DiscountSystem.class) {
                if (instance == null) {
                    instance = new DiscountSystem();
                }
            }
        }
        return instance;
    }

    public void setLoyaltyDiscount(double discount) {
        this.loyaltyDiscount = discount;
    }

    public void setSeasonalDiscount(double discount) {
        this.seasonalDiscount = discount;
    }

    public double calculateDiscount(double originalPrice, int orderCount, boolean isSeasonalPromo) {
        double discount = 0;

        if (orderCount > 10) {
            discount += (originalPrice * bulkDiscount) / 100;
        }

        if (orderCount > 5) {
            discount += (originalPrice * loyaltyDiscount) / 100;
        }

        if (isSeasonalPromo) {
            discount += (originalPrice * seasonalDiscount) / 100;
        }

        return discount;
    }

    public double getDiscountedPrice(double originalPrice, int orderCount, boolean isSeasonalPromo) {
        return originalPrice - calculateDiscount(originalPrice, orderCount, isSeasonalPromo);
    }

    public String getDiscountInfo() {
        return "Скидки: Верность=" + loyaltyDiscount + "%, Опт=" + bulkDiscount + "%, Сезонная=" + seasonalDiscount + "%";
    }
}
