package org.example.validation;

import org.example.model.Guest;

public abstract class BarCheckHandler {
    private BarCheckHandler next;

    public BarCheckHandler setNext(BarCheckHandler next) {
        this.next = next;
        return next;
    }

    public boolean handle(Guest guest, double drinkCost) {
        if (!check(guest, drinkCost)) {
            return false;
        }
        return next == null || next.handle(guest, drinkCost);
    }

    protected abstract boolean check(Guest guest, double drinkCoast);
}
