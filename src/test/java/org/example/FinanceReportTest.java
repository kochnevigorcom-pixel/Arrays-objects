package org.example;

import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class FinanceReportTest {

    @Test
    void testPaymentCreationAndToString() {
        Payment p = new Payment("Иванов Иван", 17, 11, 2026, 12550);
        assertEquals("Иванов Иван", p.getFio());
        assertEquals(17, p.getDay());
        assertEquals(11, p.getMonth());
        assertEquals(2026, p.getYear());
        assertEquals(12550, p.getAmount());

        String str = p.toString();
        assertTrue(str.contains("Иванов Иван"));
        assertTrue(str.contains("125 руб. 50 коп."));
    }

    @Test
    void testFinanceReportAndDeepCopy() {
        Payment[] payments = {
                new Payment("Петров Пётр", 10, 5, 2026, 5000),
                new Payment("Иванов Иван", 17, 11, 2026, 12000)
        };
        FinanceReport report = new FinanceReport(payments, "Сидоров Сидор", 1, 12, 2026);

        assertEquals(2, report.getPaymentsCount());
        assertEquals("Сидоров Сидор", report.getReporterFio());

        FinanceReport copy = new FinanceReport(report);
        assertEquals(report.getPaymentsCount(), copy.getPaymentsCount());
        assertEquals(report.getReporterFio(), copy.getReporterFio());

        assertNotSame(report.getPayment(0), copy.getPayment(0));
    }

    @Test
    void testProcessorFilters() {
        Payment[] payments = {
                new Payment("Иванов Иван", 10, 5, 2026, 5000),
                new Payment("Смирнов Алексей", 17, 11, 2026, 15000),
                new Payment("Ильин Алексей", 20, 11, 2026, 2000)
        };
        FinanceReport report = new FinanceReport(payments, "Автор", 1, 1, 2026);

        FinanceReport filteredByInitial = FinanceReportProcessor.getPaymentsByLastNameInitial(report, 'И');
        assertEquals(2, filteredByInitial.getPaymentsCount());

        FinanceReport filteredLessThan = FinanceReportProcessor.getPaymentsLessThan(report, 10000);
        assertEquals(2, filteredLessThan.getPaymentsCount());
    }

    @Test
    void testProcessorDateAndMonths() {
        Payment[] payments = {
                new Payment("Иванов Иван", 17, 11, 2026, 5000),
                new Payment("Петров Пётр", 17, 11, 2026, 3000),
                new Payment("Петров Пётр", 17, 10, 2026, 3000)
        };
        FinanceReport report = new FinanceReport(payments, "Автор", 1, 1, 2026);

        int total = FinanceReportProcessor.getTotalAmountByDate(report, "17.11.2026");
        assertEquals(8000, total);

        List<String> emptyMonths = FinanceReportProcessor.getMonthsWithoutPayments(report, 2026);
        assertEquals(10, emptyMonths.size());
        assertFalse(emptyMonths.contains("Ноябрь"));
    }
}