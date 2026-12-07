package bank.task2;

import java.util.LinkedHashMap;
import java.util.Map;

public class AccountLedger {
    private final Map<String, Double> balances = new LinkedHashMap<>();

    public void openAccount(String accountId, double initialBalance) {
        balances.put(accountId, initialBalance);
    }

    public void applyAdjustment(String accountId, double delta) {
        if (!balances.containsKey(accountId)) {
            throw new IllegalArgumentException("Рахунок не знайдено: " + accountId);
        }
        balances.put(accountId, balances.get(accountId) + delta);
    }

    public LedgerMemento saveCheckpoint(String checkpointName) {
        return new LedgerMemento(checkpointName, balances);
    }

    public void restoreCheckpoint(LedgerMemento memento) {
        this.balances.clear();
        this.balances.putAll(memento.getSavedBalances());
    }

    public String getBalancesState() {
        StringBuilder sb = new StringBuilder("{ ");
        balances.forEach((acc, bal) -> sb.append(String.format("%s: %.2f грн; ", acc, bal)));
        sb.append("}");
        return sb.toString();
    }
}