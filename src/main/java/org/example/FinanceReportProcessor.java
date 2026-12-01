//11 12
package org.example;

import java.util.ArrayList;
import java.util.List;

public class FinanceReportProcessor {

    public static FinanceReport getPaymentsByLastNameInitial(FinanceReport report, char initial) {
        List<Payment> filtered = new ArrayList<>();

        for (int i = 0; i < report.getPaymentsCount(); i++) {
            Payment p = report.getPayment(i);
            String fio = p.getFio();
            if (fio != null && !fio.isEmpty()) {
                char firstChar = Character.toUpperCase(fio.charAt(0));
                if (firstChar == Character.toUpperCase(initial)) {
                    filtered.add(p);
                }
            }
        }

        Payment[] resultArray = filtered.toArray(new Payment[0]);
        return new FinanceReport(resultArray, report.getReporterFio(), 1, 1, 2026);
    }

    public static FinanceReport getPaymentsLessThan(FinanceReport report, int thresholdAmount) {
        List<Payment> filtered = new ArrayList<>();

        for (int i = 0; i < report.getPaymentsCount(); i++) {
            Payment p = report.getPayment(i);
            if (p.getAmount() < thresholdAmount) {
                filtered.add(p);
            }
        }

        Payment[] resultArray = filtered.toArray(new Payment[0]);
        return new FinanceReport(resultArray, report.getReporterFio(), 1, 1, 2026);
    }

    public static int getTotalAmountByDate(FinanceReport report, String dateStr) {
        String[] parts = dateStr.split("\\.");
        if (parts.length != 3) {
            return 0;
        }

        int targetDay = Integer.parseInt(parts[0]);
        int targetMonth = Integer.parseInt(parts[1]);
        int targetYear = Integer.parseInt(parts[2]);

        if (targetYear < 100) {
            targetYear += 2000;
        }

        int totalSum = 0;
        for (int i = 0; i < report.getPaymentsCount(); i++) {
            Payment p = report.getPayment(i);
            if (p.getDay() == targetDay && p.getMonth() == targetMonth && p.getYear() == targetYear) {
                totalSum += p.getAmount();
            }
        }
        return totalSum;
    }

    public static List<String> getMonthsWithoutPayments(FinanceReport report, int year) {
        boolean[] hasPayment = new boolean[12];

        for (int i = 0; i < report.getPaymentsCount(); i++) {
            Payment p = report.getPayment(i);
            if (p.getYear() == year) {
                int month = p.getMonth();
                if (month >= 1 && month <= 12) {
                    hasPayment[month - 1] = true;
                }
            }
        }

        String[] monthNames = {
                "Январь", "Февраль", "Март", "Апрель", "Май", "Июнь",
                "Июль", "Август", "Сентябрь", "Октябрь", "Ноябрь", "Декабрь"
        };

        List<String> emptyMonths = new ArrayList<>();
        for (int i = 0; i < 12; i++) {
            if (!hasPayment[i]) {
                emptyMonths.add(monthNames[i]);
            }
        }
        return emptyMonths;
    }
}