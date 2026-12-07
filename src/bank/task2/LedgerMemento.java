package bank.task2;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public final class LedgerMemento {
    private final String checkpointName;
    private final Map<String, Double> balancesSnapshot;

    // Package-private конструктор: створити знімок може лише AccountLedger
    LedgerMemento(String checkpointName, Map<String, Double> balances) {
        this.checkpointName = checkpointName;
        this.balancesSnapshot = Collections.unmodifiableMap(new LinkedHashMap<>(balances));
    }

    public String getCheckpointName() {
        return checkpointName;
    }

    // Package-private геттер: прочитати внутрішній стан може лише AccountLedger
    Map<String, Double> getSavedBalances() {
        return balancesSnapshot;
    }
}