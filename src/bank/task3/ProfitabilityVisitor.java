// bank/task3/ProfitabilityVisitor.java
package bank.task3;

import bank.util.EventLogger;

public class ProfitabilityVisitor implements ProductVisitor {
    private double netBankProfit = 0.0;

    @Override
    public void visitDeposit(Deposit deposit) {
        // Банк сплачує відсотки клієнту (витрата), але заробляє на розміщенні ресурсу (+4% маржі)
        double profit = deposit.getBalance() * 0.04;
        netBankProfit += profit;
        EventLogger.log("ProfitabilityVisitor", String.format("Депозит %s: чиста маржа банку +%.2f грн", deposit.getContractId(), profit));
    }

    @Override
    public void visitCredit(Credit credit) {
        double profit = credit.getDebtAmount() * (credit.getAnnualRate() / 100.0);
        netBankProfit += profit;
        EventLogger.log("ProfitabilityVisitor", String.format("Кредит %s: річний дохід банку +%.2f грн", credit.getContractId(), profit));
    }

    @Override
    public void visitCard(Card card) {
        double profit = card.getAnnualFee() + (card.getCreditLimitUsed() * 0.28);
        netBankProfit += profit;
        EventLogger.log("ProfitabilityVisitor", String.format("Картка %s: комісія та відсотки +%.2f грн", card.getMaskedNumber(), profit));
    }

    @Override
    public void visitInvestmentAccount(InvestmentAccount investment) {
        double profit = investment.getAssetsValue() * (investment.getManagementFeeRate() / 100.0);
        netBankProfit += profit;
        EventLogger.log("ProfitabilityVisitor", String.format("Інвестрахунок %s: плата за управління +%.2f грн", investment.getPortfolioCode(), profit));
    }

    public double getNetBankProfit() {
        return netBankProfit;
    }
}