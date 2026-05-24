package com.pizzeria.payment;


public interface PaymentProcessor {
    boolean processPayment(double amount);
    String getPaymentType();
}
