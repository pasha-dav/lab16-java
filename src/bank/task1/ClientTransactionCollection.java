package bank.task1;

import java.util.ArrayList;
import java.util.List;

public class ClientTransactionCollection {
    private final List<Account> accounts = new ArrayList<>();

    public void addAccount(Account account) {
        accounts.add(account);
    }

    List<Transaction> extractAllRawTransactions() {
        List<Transaction> result = new ArrayList<>();
        for (Account acc : accounts) {
            result.addAll(acc.getAllInternalTransactions());
        }
        return result;
    }

    public TransactionIterator createLatestIterator(int limit) {
        return new LatestTransactionsIterator(this, limit);
    }

    public TransactionIterator createYearlyChronologicalIterator(int year) {
        return new YearlyChronologicalIterator(this, year);
    }

    public TransactionIterator createFinMonitoringIterator(double threshold) {
        return new FinMonitoringIterator(this, threshold);
    }
}