package bank.task1;

import java.time.LocalDate;

public class Transaction {
    private final String id;
    private final String accountNumber;
    private final LocalDate date;
    private final double amount;
    private final String description;

    public Transaction(String id, String accountNumber, LocalDate date, double amount, String description) {
        this.id = id;
        this.accountNumber = accountNumber;
        this.date = date;
        this.amount = amount;
        this.description = description;
    }

    public String getId() { return id; }
    public String getAccountNumber() { return accountNumber; }
    public LocalDate getDate() { return date; }
    public double getAmount() { return amount; }

    @Override
    public String toString() {
        return String.format("%s | Рахунок: %s | Дата: %s | Сума: %.2f грн (%s)",
                id, accountNumber, date, amount, description);
    }
}