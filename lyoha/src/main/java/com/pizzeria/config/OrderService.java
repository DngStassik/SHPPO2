package com.pizzeria.config;

import com.pizzeria.model.*;
import com.pizzeria.pricing.*;
import com.pizzeria.discount.*;
import org.springframework.stereotype.Service;

import java.util.UUID;


@Service
public class OrderService {
    private final DiscountManager discountManager;
    private final PricingStrategy pricingStrategy;
    
    public OrderService(DiscountManager discountManager, PricingStrategy pricingStrategy) {
        this.discountManager = discountManager;
        this.pricingStrategy = pricingStrategy;
        System.out.println("[DI] OrderService инициализирован");
    }
    
    public Order createOrder(String customerId, String address) {
        System.out.println("[SERVICE] Создание заказа для клиента: " + customerId);
        Order order = new Order(UUID.randomUUID().toString(), customerId, address);
        System.out.println("[SERVICE] Заказ создан с ID: " + order.getOrderId());
        return order;
    }
    
    public double calculatePrice(Order order) {
        double price = pricingStrategy.calculatePrice(order.getPizzas());
        System.out.println("[SERVICE] Рассчитана цена заказа: " + price);
        return price;
    }
    
    public boolean applyDiscount(Order order, String promoCode) {
        System.out.println("[SERVICE] Попытка применить промокод: " + promoCode);
        double discount = discountManager.applyPromoCode(promoCode, order);
        if (discount > 0) {
            System.out.println("[SERVICE] Промокод успешно применён. Скидка: " + discount + "%");
            return true;
        } else {
            System.out.println("[SERVICE] Промокод не найден или не подходит для заказа");
            return false;
        }
    }
}
