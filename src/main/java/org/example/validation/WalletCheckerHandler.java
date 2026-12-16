package org.example.validation;

import org.example.model.Guest;

public class WalletCheckerHandler extends BarCheckHandler {
    @Override
    protected boolean check(Guest guest, double drinkCost) {
        System.out.println("[Проверка 3] Хватит ли денег?");
        if (guest.getMoney() < drinkCost) {
            System.out.println("Отказ: Не хватает денег на счету (" + guest.getMoney() + " < " + drinkCost + ")");
            return false;
        }
        return true;
    }
}
