package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TaxDeclarationTest {

    @Test
    void testIncomeStatementCreationAndCopy() {
        double[] incomes = {1000, 2000, 3000, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        IncomeStatement statement = new IncomeStatement(2026, "Иванов И.И.", "ООО «ТехноПром»", incomes);

        assertEquals(2026, statement.getYear());
        assertEquals("Иванов И.И.", statement.getFio());
        assertEquals("ООО «ТехноПром»", statement.getOrganizationName());

        double[] retrievedIncomes = statement.getMonthlyIncomes();
        assertArrayEquals(incomes, retrievedIncomes);

        assertNotSame(incomes, retrievedIncomes);
    }

    @Test
    void testTaxDeclarationLowIncomeNoTax() {
        double[] incomes = {1000, 1000, 1000, 1000, 1000, 1000, 1000, 1000, 1000, 1000, 1000, 1000};
        IncomeStatement statement = new IncomeStatement(2026, "Иванов И.И.", "Компания А", incomes);

        TaxDeclaration declaration = new TaxDeclaration(2026, "Иванов И.И.", statement);

        assertEquals(2026, declaration.getYear());
        assertEquals("Иванов И.И.", declaration.getFio());

        assertEquals(0.0, declaration.getTotalYearTax(), 0.001);

        for (double tax : declaration.getAccruedTaxColumn()) {
            assertEquals(0.0, tax, 0.001);
        }
    }

    @Test
    void testTaxDeclarationProgressiveScale() {
        double[] incomes = {300000, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        IncomeStatement statement = new IncomeStatement(2026, "Петров П.П.", "АО «Гигант»", incomes);

        TaxDeclaration declaration = new TaxDeclaration(2026, "Петров П.П.", statement);

        double[] cumulative = declaration.getCumulativeIncomeColumn();
        double[] taxes = declaration.getAccruedTaxColumn();

        assertEquals(300000.0, cumulative[0], 0.001);

        double expectedTax = (240000 - 24000) * 0.13 + (300000 - 240000) * 0.20;

        assertEquals(expectedTax, taxes[0], 0.001);
        assertEquals(expectedTax, declaration.getTotalYearTax(), 0.001);
    }

    @Test
    void testTaxDeclarationMultipleSources() {
        double[] incomes1 = {15000, 15000, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        double[] incomes2 = {10000, 10000, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};

        IncomeStatement stmt1 = new IncomeStatement(2026, "Сидоров С.С.", "ООО Рога", incomes1);
        IncomeStatement stmt2 = new IncomeStatement(2026, "Сидоров С.С.", "ЗАО Копыта", incomes2);

        TaxDeclaration declaration = new TaxDeclaration(2026, "Сидоров С.С.", stmt1, stmt2);

        double[] monthly = declaration.getMonthlyIncomeColumn();

        assertEquals(25000.0, monthly[0], 0.001);
        assertEquals(25000.0, monthly[1], 0.001);
        assertEquals(0.0, monthly[2], 0.001);

        assertEquals(12, declaration.getMonthlyIncomeColumn().length);
        assertEquals(12, declaration.getCumulativeIncomeColumn().length);
        assertEquals(12, declaration.getAccruedTaxColumn().length);
    }
}