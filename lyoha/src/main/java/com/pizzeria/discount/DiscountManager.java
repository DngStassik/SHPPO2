package com.pizzeria.discount;

import java.util.*;
import com.pizzeria.model.Order;

public class DiscountManager {
    private Map<String, PromoCode> promoCodes;
    private Set<String> regularCustomers;

    public DiscountManager() {
        this.promoCodes = new HashMap<>();
        this.regularCustomers = new HashSet<>();
        initializePromoCodes();
        initializeRegularCustomers();
    }

    private void initializePromoCodes() {
        promoCodes.put("24IVT2", new PromoCode("24IVT2", 15, new NoCondition()));
        promoCodes.put("MIN500", new PromoCode("MIN500", 20, new MinPriceCondition(500)));
        promoCodes.put("PIZZA3", new PromoCode("PIZZA3", 25, new MinPizzaCountCondition(3)));
    }

    private void initializeRegularCustomers() {
        regularCustomers.add("Иван");
        regularCustomers.add("Мария");
        regularCustomers.add("Петр");
    }

    public double applyPromoCode(String code, Order order) {
        PromoCode promo = promoCodes.get(code);
        if (promo != null && promo.canApply(order)) {
            return promo.getDiscountPercent();
        }
        return 0;
    }

    public double applyRegularCustomerDiscount(String username) {
        if (regularCustomers.contains(username)) {
            return 10;
        }
        return 0;
    }

    public boolean isValidPromoCode(String code, Order order) {
        PromoCode promo = promoCodes.get(code);
        return promo != null && promo.canApply(order);
    }

    public boolean isRegularCustomer(String username) {
        return regularCustomers.contains(username);
    }

    public void addRegularCustomer(String username) {
        regularCustomers.add(username);
    }

    public void addPromoCode(String code, double discountPercent) {
        promoCodes.put(code, new PromoCode(code, discountPercent, new NoCondition()));
    }

    public void addPromoCode(String code, double discountPercent, PromocodeCondition condition) {
        promoCodes.put(code, new PromoCode(code, discountPercent, condition));
    }

    public List<PromoCode> getAllPromoCodes() {
        return new ArrayList<>(promoCodes.values());
    }

    public List<String> getAllRegularCustomers() {
        return new ArrayList<>(regularCustomers);
    }
}
