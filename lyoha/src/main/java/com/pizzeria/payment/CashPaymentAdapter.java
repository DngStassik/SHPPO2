package com.pizzeria.payment;


public class CashPaymentAdapter implements PaymentProcessor {
    @Override
    public boolean processPayment(double amount) {
        System.out.println("💵 Оплата наличными: " + amount + " руб.");
        return true;
    }

    @Override
    public String getPaymentType() {
        return "Наличные";
    }
}
