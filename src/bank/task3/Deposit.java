// bank/task3/Deposit.java
package bank.task3;

public class Deposit implements BankProduct {
    private final String contractId;
    private final double balance;
    private final double annualRate;

    public Deposit(String contractId, double balance, double annualRate) {
        this.contractId = contractId;
        this.balance = balance;
        this.annualRate = annualRate;
    }

    public String getContractId() { return contractId; }
    public double getBalance() { return balance; }
    public double getAnnualRate() { return annualRate; }

    @Override
    public void accept(ProductVisitor visitor) {
        visitor.visitDeposit(this);
    }
}