package com.pizzeria.discount;

import com.pizzeria.model.Order;

public class PromoCode {
    private String code;
    private double discountPercent;
    private boolean active;
    private PromocodeCondition condition;

    public PromoCode(String code, double discountPercent) {
        this.code = code;
        this.discountPercent = discountPercent;
        this.active = true;
        this.condition = new NoCondition();
    }

    public PromoCode(String code, double discountPercent, PromocodeCondition condition) {
        this.code = code;
        this.discountPercent = discountPercent;
        this.active = true;
        this.condition = condition;
    }

    public String getCode() {
        return code;
    }

    public double getDiscountPercent() {
        return discountPercent;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public PromocodeCondition getCondition() {
        return condition;
    }

    public void setCondition(PromocodeCondition condition) {
        this.condition = condition;
    }

    public boolean canApply(Order order) {
        return active && condition.isSatisfied(order);
    }

    @Override
    public String toString() {
        return code + " - " + discountPercent + "% скидка (" + condition.getDescription() + ")";
    }
}
