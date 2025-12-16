package model;

public class Prepayment {
    private int month;
    private double amount;

    public Prepayment(int month, double amount) {
        this.month = month;
        this.amount = amount;
    }

    // Getters
    public int getMonth() {
        return month;
    }

    public double getAmount() {
        return amount;
    }
}
