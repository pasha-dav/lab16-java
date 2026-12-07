package bank.task1;

import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

public class LatestTransactionsIterator implements TransactionIterator {
    private final List<Transaction> items;
    private int cursor = 0;

    public LatestTransactionsIterator(ClientTransactionCollection collection, int limit) {
        this.items = collection.extractAllRawTransactions().stream()
                .sorted(Comparator.comparing(Transaction::getDate).reversed())
                .limit(limit)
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