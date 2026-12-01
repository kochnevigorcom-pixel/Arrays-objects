//13
package org.example;

public class IncomeStatement {
    private final int year;
    private final String fio;
    private final String organizationName;
    private final double[] monthlyIncomes; // массив из 12 чисел (по месяцам)

    public IncomeStatement(int year, String fio, String organizationName, double[] monthlyIncomes) {
        this.year = year;
        this.fio = fio;
        this.organizationName = organizationName;

        this.monthlyIncomes = new double[12];
        if (monthlyIncomes != null) {
            System.arraycopy(monthlyIncomes, 0, this.monthlyIncomes, 0, Math.min(monthlyIncomes.length, 12));
        }
    }

    public int getYear() {
        return year;
    }

    public String getFio() {
        return fio;
    }

    public String getOrganizationName() {
        return organizationName;
    }

    public double[] getMonthlyIncomes() {
        double[] copy = new double[12];
        System.arraycopy(monthlyIncomes, 0, copy, 0, 12);
        return copy;
    }
}