package org.example.validation;

import org.example.model.Guest;

public class AgeCheckHandler extends BarCheckHandler{
    @Override
    protected boolean check(Guest guest, double drinkCoast) {
        System.out.println("[Проверка 1] Бармен просит паспорт...");
        if (guest.getAge() < 18) {
            System.out.println("Отказ: Гостю " + guest.getName() + " нет 18 лет!");
            return false;
        }
        return true;
    }
}
