// bank/task3/ClientReportVisitor.java (Нова операція, додана одним класом без зміни продуктів)
package bank.task3;

import bank.util.EventLogger;

public class ClientReportVisitor implements ProductVisitor {
    private final StringBuilder report = new StringBuilder();

    @Override
    public void visitDeposit(Deposit deposit) {
        String line = String.format("Депозит %s: залишок %.2f грн під %.1f%% річних",
                deposit.getContractId(), deposit.getBalance(), deposit.getAnnualRate());
        report.append("  • ").append(line).append("\n");
        EventLogger.log("ClientReportVisitor", "Додано рядок звіту -> " + line);
    }

    @Override
    public void visitCredit(Credit credit) {
        String line = String.format("Кредит %s: заборгованість %.2f грн (прострочення: %d дн.)",
                credit.getContractId(), credit.getDebtAmount(), credit.getOverdueDays());
        report.append("  • ").append(line).append("\n");
        EventLogger.log("ClientReportVisitor", "Додано рядок звіту -> " + line);
    }

    @Override
    public void visitCard(Card card) {
        String line = String.format("Картка %s: власні кошти %.2f грн, використано кредитного ліміту %.2f грн",
                card.getMaskedNumber(), card.getOwnFunds(), card.getCreditLimitUsed());
        report.append("  • ").append(line).append("\n");
        EventLogger.log("ClientReportVisitor", "Додано рядок звіту -> " + line);
    }

    @Override
    public void visitInvestmentAccount(InvestmentAccount investment) {
        String line = String.format("Інвестиційний рахунок %s: вартість активів %.2f грн",
                investment.getPortfolioCode(), investment.getAssetsValue());
        report.append("  • ").append(line).append("\n");
        EventLogger.log("ClientReportVisitor", "Додано рядок звіту -> " + line);
    }

    public String getFormattedReport() {
        return report.toString();
    }
}