package org.example.payment;

public class BarTabStrategy implements BarPaymentStrategy{
    private final int tableNumber;

    public BarTabStrategy(int tableNumber) {
        if (tableNumber <= 0) {
            throw new IllegalArgumentException("Номер столика должен быть больше нуля");
        }
        this.tableNumber = tableNumber;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Сумма " + amount + " руб. записана на депозит столика №" + tableNumber);    }
}
