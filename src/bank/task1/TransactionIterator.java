package bank.task1;

public interface TransactionIterator {
    boolean hasNext();
    Transaction next();
}