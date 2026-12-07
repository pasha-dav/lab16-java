package bank;

import bank.task1.*;
import bank.task2.*;
import bank.task3.*;
import bank.util.EventLogger;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        runTask1Scenario();
        System.out.println("\n" + "=".repeat(80) + "\n");
        runTask2Scenario();
        System.out.println("\n" + "=".repeat(80) + "\n");
        runTask3Scenario();
    }

    // Демонстраційний сценарій Завдання 1 (Iterator)
    private static void runTask1Scenario() {
        EventLogger.resetTime();
        EventLogger.log("Main", "=== ЗАВДАННЯ 1: ОБХІД ОПЕРАЦІЙ КЛІЄНТА (ITERATOR) ===");

        ClientTransactionCollection clientTransactions = new ClientTransactionCollection();

        Account uahAcc = new Account("UA2600001");
        uahAcc.addArchivedTransaction(YearMonth.of(2025, 11), new Transaction("TX-01", "UA2600001", LocalDate.of(2025, 11, 15), 12000.0, "Оплата оренди (архів 2025)"));
        uahAcc.addArchivedTransaction(YearMonth.of(2026, 1), new Transaction("TX-02", "UA2600001", LocalDate.of(2026, 1, 10), 450000.0, "Купівля авто (архів січень)"));
        uahAcc.addArchivedTransaction(YearMonth.of(2026, 3), new Transaction("TX-03", "UA2600001", LocalDate.of(2026, 3, 22), 8500.0, "Техніка"));
        uahAcc.addArchivedTransaction(YearMonth.of(2026, 5), new Transaction("TX-04", "UA2600001", LocalDate.of(2026, 5, 5), 620000.0, "Нерухомість (перший внесок)"));
        uahAcc.addCurrentTransaction(new Transaction("TX-05", "UA2600001", LocalDate.of(2026, 12, 1), 1500.0, "Супермаркет"));
        uahAcc.addCurrentTransaction(new Transaction("TX-06", "UA2600001", LocalDate.of(2026, 12, 4), 4200.0, "Пальне"));

        Account usdAcc = new Account("UA2600002");
        usdAcc.addArchivedTransaction(YearMonth.of(2026, 2), new Transaction("TX-07", "UA2600002", LocalDate.of(2026, 2, 14), 35000.0, "IT-контракт"));
        usdAcc.addArchivedTransaction(YearMonth.of(2026, 7), new Transaction("TX-08", "UA2600002", LocalDate.of(2026, 7, 19), 510000.0, "Інвестиційний переказ"));
        usdAcc.addArchivedTransaction(YearMonth.of(2026, 9), new Transaction("TX-09", "UA2600002", LocalDate.of(2026, 9, 30), 19500.0, "Медичні послуги"));
        usdAcc.addCurrentTransaction(new Transaction("TX-10", "UA2600002", LocalDate.of(2026, 12, 2), 9800.0, "Авіаквитки"));
        usdAcc.addCurrentTransaction(new Transaction("TX-11", "UA2600002", LocalDate.of(2026, 12, 3), 2400.0, "Готель"));

        clientTransactions.addAccount(uahAcc);
        clientTransactions.addAccount(usdAcc);
        EventLogger.log("Collection", "Завантажено 11 операцій у 2 рахунки (поточні місяці + архівні блоки).");

        // 1. 10 останніх операцій
        EventLogger.log("OnlineBanking", "--- 1. Виведення 10 останніх операцій від найновіших ---");
        TransactionIterator latestIt = clientTransactions.createLatestIterator(10);
        int count = 1;
        while (latestIt.hasNext()) {
            EventLogger.log("OnlineBanking", String.format("#%d: %s", count++, latestIt.next()));
        }

        // 2. Операції за 2026 рік у хронологічному порядку
        EventLogger.log("TaxReport", "--- 2. Податковий звіт за 2026 рік (хронологічно) ---");
        TransactionIterator yearlyIt = clientTransactions.createYearlyChronologicalIterator(2026);
        while (yearlyIt.hasNext()) {
            EventLogger.log("TaxReport", yearlyIt.next().toString());
        }

        // 3. Одночасний незалежний обхід фінмоніторингу (> 400 000 грн) та онлайн-банкінгу
        EventLogger.log("ParallelWalk", "--- 3. Одночасний незалежний обхід: Фінмоніторинг (> 400 000 грн) та Онлайн-банкінг ---");
        TransactionIterator finMonIt = clientTransactions.createFinMonitoringIterator(400_000.0);
        TransactionIterator concurrentLatestIt = clientTransactions.createLatestIterator(3);

        while (finMonIt.hasNext() || concurrentLatestIt.hasNext()) {
            if (finMonIt.hasNext()) {
                EventLogger.log("FinMonitoring", "ПІДЛЯГАЄ ПЕРЕВІРЦІ: " + finMonIt.next());
            }
            if (concurrentLatestIt.hasNext()) {
                EventLogger.log("OnlineBanking-2", "Паралельний перегляд останніх: " + concurrentLatestIt.next());
            }
        }
    }

    // Демонстраційний сценарій Завдання 2 (Memento)
    private static void runTask2Scenario() {
        EventLogger.resetTime();
        EventLogger.log("Main", "=== ЗАВДАННЯ 2: ВІДКАТ ОПЕРАЦІЙНОГО ДНЯ (MEMENTO) ===");

        AccountLedger ledger = new AccountLedger();
        DayHistoryCaretaker history = new DayHistoryCaretaker();

        ledger.openAccount("CORP-101", 1_000_000.00);
        ledger.openAccount("CORP-202", 500_000.00);
        EventLogger.log("Ledger", "Стан на початку дня: " + ledger.getBalancesState());

        // Збереження першої контрольної точки
        history.save(ledger.saveCheckpoint("Початок дня"));
        EventLogger.log("Caretaker", "Збережено контрольну точку 'Початок дня'.");

        // Проведення штатних операцій
        ledger.applyAdjustment("CORP-101", -150_000.00);
        ledger.applyAdjustment("CORP-202", +150_000.00);
        EventLogger.log("Ledger", "Проведено штатний переказ 150 000 грн. Поточний стан: " + ledger.getBalancesState());

        // Збереження другої контрольної точки
        history.save(ledger.saveCheckpoint("Перед закриттям"));
        EventLogger.log("Caretaker", "Збережено контрольну точку 'Перед закриттям'.");

        // Помилкові коригування
        ledger.applyAdjustment("CORP-101", -900_000.00);
        ledger.applyAdjustment("CORP-202", -400_000.00);
        EventLogger.log("Treasury", "ПОМИЛКОВЕ коригування залишків! Стан ДО відкату: " + ledger.getBalancesState());

        // Відновлення другої контрольної точки
        ledger.restoreCheckpoint(history.get("Перед закриттям"));
        EventLogger.log("Ledger", "Відновлено точку 'Перед закриттям'. Стан ПІСЛЯ відкату: " + ledger.getBalancesState());

        // Відновлення першої контрольної точки
        ledger.restoreCheckpoint(history.get("Початок дня"));
        EventLogger.log("Ledger", "Відновлено точку 'Початок дня'. Стан ПІСЛЯ відкату: " + ledger.getBalancesState());
    }

    // Демонстраційний сценарій Завдання 3 (Visitor)
    private static void runTask3Scenario() {
        EventLogger.resetTime();
        EventLogger.log("Main", "=== ЗАВДАННЯ 3: ОПЕРАЦІЇ НАД БАНКІВСЬКИМИ ПРОДУКТАМИ (VISITOR) ===");

        List<BankProduct> clientPortfolio = List.of(
                new Deposit("DEP-771", 200_000.0, 14.5),
                new Credit("CRD-304", 100_000.0, 22.0, 45),
                new Card("4149 **** **** 8812", 15_000.0, 10_000.0, 500.0),
                new InvestmentAccount("INV-909", 500_000.0, 1.5)
        );
        EventLogger.log("Portfolio", "Сформовано портфель клієнта з 4 продуктів (Депозит, Кредит, Картка, Інвестрахунок).");

        // 1. Розрахунок резервів за вимогами НБУ
        EventLogger.log("Main", "--- 1. Розрахунок обов'язкових резервів НБУ ---");
        NbuReserveVisitor reserveVisitor = new NbuReserveVisitor();
        for (BankProduct product : clientPortfolio) {
            product.accept(reserveVisitor);
        }
        EventLogger.log("NbuReserveVisitor", String.format("ПІДСУМОК: Загальний резерв НБУ = %.2f грн", reserveVisitor.getTotalReserve()));

        // 2. Розрахунок прибутковості для банку
        EventLogger.log("Main", "--- 2. Розрахунок прибутковості портфеля для банку ---");
        ProfitabilityVisitor profitVisitor = new ProfitabilityVisitor();
        for (BankProduct product : clientPortfolio) {
            product.accept(profitVisitor);
        }
        EventLogger.log("ProfitabilityVisitor", String.format("ПІДСУМОК: Очікуваний річний прибуток банку = %.2f грн", profitVisitor.getNetBankProfit()));

        // 3. Нова операція «Звіт для клієнта», додана одним класом без зміни класів продуктів
        EventLogger.log("Main", "--- 3. Формування виписки-звіту для клієнта ---");
        ClientReportVisitor reportVisitor = new ClientReportVisitor();
        for (BankProduct product : clientPortfolio) {
            product.accept(reportVisitor);
        }
        EventLogger.log("ClientReportVisitor", "Згенерований звіт для клієнта:\n" + reportVisitor.getFormattedReport());
    }
}