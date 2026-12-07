// bank/task3/NbuReserveVisitor.java
package bank.task3;

import bank.util.EventLogger;

public class NbuReserveVisitor implements ProductVisitor {
    private double totalReserve = 0.0;

    @Override
    public void visitDeposit(Deposit deposit) {
        double reserve = deposit.getBalance() * 0.05; // 5% обов'язковий резерв
        totalReserve += reserve;
        EventLogger.log("NbuReserveVisitor", String.format("Депозит %s: резерв %.2f грн (5%%)", deposit.getContractId(), reserve));
    }

    @Override
    public void visitCredit(Credit credit) {
        double rate = credit.getOverdueDays() > 30 ? 0.50 : 0.15; // 50% при простроченні > 30 днів, інакше 15%
        double reserve = credit.getDebtAmount() * rate;
        totalReserve += reserve;
        EventLogger.log("NbuReserveVisitor", String.format("Кредит %s: резерв %.2f грн (ставка %.0f%%)", credit.getContractId(), reserve, rate * 100));
    }

    @Override
    public void visitCard(Card card) {
        double reserve = card.getCreditLimitUsed() * 0.20; // 20% під використаний кредитний ліміт
        totalReserve += reserve;
        EventLogger.log("NbuReserveVisitor", String.format("Картка %s: резерв %.2f грн (20%% від ліміту)", card.getMaskedNumber(), reserve));
    }

    @Override
    public void visitInvestmentAccount(InvestmentAccount investment) {
        double reserve = investment.getAssetsValue() * 0.02; // 2% гарантійний резерв
        totalReserve += reserve;
        EventLogger.log("NbuReserveVisitor", String.format("Інвестрахунок %s: резерв %.2f грн (2%%)", investment.getPortfolioCode(), reserve));
    }

    public double getTotalReserve() {
        return totalReserve;
    }
}