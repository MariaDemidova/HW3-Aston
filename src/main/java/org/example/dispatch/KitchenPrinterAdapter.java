package org.example.dispatch;

import java.util.Objects;

public class KitchenPrinterAdapter implements BarOrderDispatcher{
    private final OldKitchenPrinter oldPrinter;

    public KitchenPrinterAdapter(OldKitchenPrinter oldPrinter) {
        this.oldPrinter = Objects.requireNonNull(oldPrinter, "Принтер не может быть null");
    }

    @Override
    public String dispatchToBar(String ticketId, String drinkDetails) {
        String digitsOnly = ticketId.replaceAll("\\D+","");
        if (digitsOnly.isEmpty()) {
            throw new IllegalArgumentException("в номере чека должны быть цифры: " + ticketId);
        }
        int numericCode = Integer.parseInt(digitsOnly);
        String formattedText = drinkDetails.toUpperCase();
        return oldPrinter.printRawTicket(numericCode, formattedText);
    }
}
