// bank/task3/InvestmentAccount.java
package bank.task3;

public class InvestmentAccount implements BankProduct {
    private final String portfolioCode;
    private final double assetsValue;
    private final double managementFeeRate;

    public InvestmentAccount(String portfolioCode, double assetsValue, double managementFeeRate) {
        this.portfolioCode = portfolioCode;
        this.assetsValue = assetsValue;
        this.managementFeeRate = managementFeeRate;
    }

    public String getPortfolioCode() { return portfolioCode; }
    public double getAssetsValue() { return assetsValue; }
    public double getManagementFeeRate() { return managementFeeRate; }

    @Override
    public void accept(ProductVisitor visitor) {
        visitor.visitInvestmentAccount(this);
    }
}