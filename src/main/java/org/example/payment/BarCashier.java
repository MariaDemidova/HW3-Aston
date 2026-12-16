package org.example.payment;

public class BarCashier {
    private BarPaymentStrategy strategy;

    public void setPaymentStrategy(BarPaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void processPayment(double amount) {
        if (strategy == null) {
            throw new IllegalArgumentException("Не выбран способ оплаты!");
        }
        strategy.pay(amount);
    }
}
