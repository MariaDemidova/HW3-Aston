package org.example.dispatch;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class BarDispatcherProxy implements BarOrderDispatcher {
    private final BarOrderDispatcher realDispatcher;
    private final boolean isPaid;
    private final Map<String, String> printedTickets = new HashMap<>();

    public BarDispatcherProxy(BarOrderDispatcher realDispatcher, boolean isPaid) {
        this.realDispatcher = Objects.requireNonNull(realDispatcher, "Диспетчер не может быть null");
        this.isPaid = isPaid;
    }

    @Override
    public String dispatchToBar(String ticketId, String drinkDetails) {
        if (!isPaid) {
            throw new IllegalArgumentException("Заказ не оплачен! Принтер заблокирован!");
        }
        if (printedTickets.containsKey(ticketId)) {
            System.out.println("[Proxy] Внимание: Чек " + ticketId + " уже отправлен бармену (" + printedTickets.get(ticketId) + "). Дубль отменён.");
            return printedTickets.get(ticketId);
        }
        String receipt = realDispatcher.dispatchToBar(ticketId, drinkDetails);
        printedTickets.put(ticketId, receipt);
        return receipt;
    }
}
