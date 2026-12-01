//13
package org.example;

public class TaxDeclaration {
    private final int year;
    private final String fio;
    private final IncomeStatement[] statements;

    private final double[] monthlyIncome;
    private final double[] cumulativeIncome;
    private final double[] accruedTax;

    public TaxDeclaration(int year, String fio, IncomeStatement... statements) {
        this.year = year;
        this.fio = fio;
        this.statements = statements != null ? statements : new IncomeStatement[0];

        this.monthlyIncome = new double[12];
        this.cumulativeIncome = new double[12];
        this.accruedTax = new double[12];

        calculateDeclaration();
    }

    private void calculateDeclaration() {
        for (int m = 0; m < 12; m++) {
            double sumForMonth = 0;
            for (IncomeStatement stmt : statements) {
                double[] inc = stmt.getMonthlyIncomes();
                if (m < inc.length) {
                    sumForMonth += inc[m];
                }
            }
            monthlyIncome[m] = sumForMonth;
        }

        double runningSum = 0;
        for (int m = 0; m < 12; m++) {
            runningSum += monthlyIncome[m];
            cumulativeIncome[m] = runningSum;
            accruedTax[m] = calculateTaxForAmount(runningSum);
        }
    }

    private double calculateTaxForAmount(double totalIncome) {
        if (totalIncome <= 24000) {
            return 0;
        } else if (totalIncome <= 240000) {
            return (totalIncome - 24000) * 0.13;
        } else {
            return (240000 - 24000) * 0.13 + (totalIncome - 240000) * 0.20;
        }
    }

    public int getYear() {
        return year;
    }

    public String getFio() {
        return fio;
    }

    public double[] getMonthlyIncomeColumn() {
        double[] copy = new double[12];
        System.arraycopy(monthlyIncome, 0, copy, 0, 12);
        return copy;
    }

    public double[] getCumulativeIncomeColumn() {
        double[] copy = new double[12];
        System.arraycopy(cumulativeIncome, 0, copy, 0, 12);
        return copy;
    }

    public double[] getAccruedTaxColumn() {
        double[] copy = new double[12];
        System.arraycopy(accruedTax, 0, copy, 0, 12);
        return copy;
    }

    public double getTotalYearTax() {
        return accruedTax[11];
    }
}