// bank/task3/Credit.java
package bank.task3;

public class Credit implements BankProduct {
    private final String contractId;
    private final double debtAmount;
    private final double annualRate;
    private final int overdueDays;

    public Credit(String contractId, double debtAmount, double annualRate, int overdueDays) {
        this.contractId = contractId;
        this.debtAmount = debtAmount;
        this.annualRate = annualRate;
        this.overdueDays = overdueDays;
    }

    public String getContractId() { return contractId; }
    public double getDebtAmount() { return debtAmount; }
    public double getAnnualRate() { return annualRate; }
    public int getOverdueDays() { return overdueDays; }

    @Override
    public void accept(ProductVisitor visitor) {
        visitor.visitCredit(this);
    }
}