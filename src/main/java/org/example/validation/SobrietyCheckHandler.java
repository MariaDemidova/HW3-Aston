package org.example.validation;

import org.example.model.Guest;

public class SobrietyCheckHandler extends BarCheckHandler {
    @Override
    protected boolean check(Guest guest, double drinkCoast) {
        System.out.println("[Проверка 2] Оценка состояния гостя...");
        if (guest.isTooDrunk()) {
            System.out.println("Гость " + guest.getName() + " уже перебрал.");
            return false;
        }
        return true;
    }
}
