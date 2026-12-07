package bank.task3;

public interface ProductVisitor {
    void visitDeposit(Deposit deposit);
    void visitCredit(Credit credit);
    void visitCard(Card card);
    void visitInvestmentAccount(InvestmentAccount investment);
}