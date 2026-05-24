package com.pizzeria.payment;


public interface CardPaymentGateway {
    void chargeCard(String cardNumber, double amount);
    boolean isSuccessful();
}
