package org.example.dispatch;

public class OldKitchenPrinter {
    public String printRawTicket(int code, String upperCaseText) {
        System.out.println("[OLD PRINTER ***] ЧЕК #" + code + " | " + upperCaseText);
        return "PRINTED-" + code;
    }
}
