//7
package org.example;

import java.util.Objects;

public class Payment {
    private String fio;
    private int day;
    private int month;
    private int year;
    private int amount;

    public Payment(String fio, int day, int month, int year, int amount) {
        this.fio = fio;
        this.day = day;
        this.month = month;
        this.year = year;
        this.amount = amount;
    }

    public String getFio() {
        return fio;
    }

    public void setFio(String fio) {
        this.fio = fio;
    }

    public int getDay() {
        return day;
    }

    public void setDay(int day) {
        this.day = day;
    }

    public int getMonth() {
        return month;
    }

    public void setMonth(int month) {
        this.month = month;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Payment payment = (Payment) o;
        return day == payment.day &&
                month == payment.month &&
                year == payment.year &&
                amount == payment.amount &&
                Objects.equals(fio, payment.fio);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fio, day, month, year, amount);
    }

    @Override
    public String toString() {
        int rubles = amount / 100;
        int kopecks = Math.abs(amount % 100);
        return String.format("Плательщик: %s, дата: %02d.%02d.%d сумма: %d руб. %02d коп.",
                fio, day, month, year, rubles, kopecks);
    }
}