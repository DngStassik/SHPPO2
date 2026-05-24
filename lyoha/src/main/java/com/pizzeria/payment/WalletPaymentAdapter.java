package com.pizzeria.payment;


public class WalletPaymentAdapter implements PaymentProcessor {
    private String walletId;

    public WalletPaymentAdapter(String walletId) {
        this.walletId = walletId;
    }

    @Override
    public boolean processPayment(double amount) {
        System.out.println("📱 Оплата электронным кошельком: " + amount + " руб.");
        System.out.println("   Кошелек: " + walletId);
        return true;
    }

    @Override
    public String getPaymentType() {
        return "E-кошелек";
    }
}
