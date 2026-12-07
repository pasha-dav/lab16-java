package bank.task1;

import java.time.YearMonth;
import java.util.*;

public class Account {
    private final String accountNumber;
    private final List<Transaction> currentMonthTransactions = new ArrayList<>();
    private final Map<YearMonth, List<Transaction>> archivedBlocks = new LinkedHashMap<>();

    public Account(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void addCurrentTransaction(Transaction tx) {
        currentMonthTransactions.add(tx);
    }

    public void addArchivedTransaction(YearMonth month, Transaction tx) {
        archivedBlocks.computeIfAbsent(month, k -> new ArrayList<>()).add(tx);
    }

     List<Transaction> getAllInternalTransactions() {
        List<Transaction> all = new ArrayList<>();
        for (List<Transaction> block : archivedBlocks.values()) {
            all.addAll(block);
        }
        all.addAll(currentMonthTransactions);
        return all;
    }

    public String getAccountNumber() {
        return accountNumber;
    }
}