package bank.task1;

import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

public class FinMonitoringIterator implements TransactionIterator {
    private final List<Transaction> items;
    private int cursor = 0;

    public FinMonitoringIterator(ClientTransactionCollection collection, double threshold) {
        this.items = collection.extractAllRawTransactions().stream()
                .filter(tx -> tx.getAmount() > threshold)
                .sorted(Comparator.comparing(Transaction::getDate))
                .collect(Collectors.toList());
    }

    @Override
    public boolean hasNext() {
        return cursor < items.size();
    }

    @Override
    public Transaction next() {
        if (!hasNext()) throw new NoSuchElementException();
        return items.get(cursor++);
    }
}