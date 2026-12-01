//8 9 10
package org.example;

import java.util.Arrays;
import java.util.Objects;

public class FinanceReport {
    private Payment[] payments;
    private String reporterFio;
    private int creationDay;
    private int creationMonth;
    private int creationYear;

    public FinanceReport(Payment[] payments, String reporterFio, int day, int month, int year) {
        this.payments = payments;
        this.reporterFio = reporterFio;
        this.creationDay = day;
        this.creationMonth = month;
        this.creationYear = year;
    }

    public FinanceReport(FinanceReport other) {
        this.reporterFio = other.reporterFio;
        this.creationDay = other.creationDay;
        this.creationMonth = other.creationMonth;
        this.creationYear = other.creationYear;

        this.payments = new Payment[other.payments.length];
        for (int i = 0; i < other.payments.length; i++) {
            Payment p = other.payments[i];
            this.payments[i] = new Payment(p.getFio(), p.getDay(), p.getMonth(), p.getYear(), p.getAmount());
        }
    }

    public int getPaymentsCount() {
        return payments.length;
    }

    public Payment getPayment(int index) {
        return payments[index];
    }

    public void setPayment(int index, Payment payment) {
        this.payments[index] = payment;
    }

    public String getReporterFio() {
        return reporterFio;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("[Автор: %s, дата: %02d.%02d.%d, Платежи: [\n",
                reporterFio, creationDay, creationMonth, creationYear));

        for (int i = 0; i < payments.length; i++) {
            sb.append("  ").append(payments[i].toString());
            if (i < payments.length - 1) {
                sb.append(",\n");
            } else {
                sb.append("\n");
            }
        }
        sb.append("]]");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        FinanceReport that = (FinanceReport) o;
        return creationDay == that.creationDay && creationMonth == that.creationMonth && creationYear == that.creationYear && Objects.deepEquals(payments, that.payments) && Objects.equals(reporterFio, that.reporterFio);
    }

    @Override
    public int hashCode() {
        return Objects.hash(Arrays.hashCode(payments), reporterFio, creationDay, creationMonth, creationYear);
    }
}