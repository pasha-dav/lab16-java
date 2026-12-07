package bank.task1;

import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

public class YearlyChronologicalIterator implements TransactionIterator {
    private final List<Transaction> items;
    private int cursor = 0;

    public YearlyChronologicalIterator(ClientTransactionCollection collection, int year) {
        this.items = collection.extractAllRawTransactions().stream()
                .filter(tx -> tx.getDate().getYear() == year)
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