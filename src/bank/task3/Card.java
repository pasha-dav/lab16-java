// bank/task3/Card.java
package bank.task3;

public class Card implements BankProduct {
    private final String maskedNumber;
    private final double ownFunds;
    private final double creditLimitUsed;
    private final double annualFee;

    public Card(String maskedNumber, double ownFunds, double creditLimitUsed, double annualFee) {
        this.maskedNumber = maskedNumber;
        this.ownFunds = ownFunds;
        this.creditLimitUsed = creditLimitUsed;
        this.annualFee = annualFee;
    }

    public String getMaskedNumber() { return maskedNumber; }
    public double getOwnFunds() { return ownFunds; }
    public double getCreditLimitUsed() { return creditLimitUsed; }
    public double getAnnualFee() { return annualFee; }

    @Override
    public void accept(ProductVisitor visitor) {
        visitor.visitCard(this);
    }
}