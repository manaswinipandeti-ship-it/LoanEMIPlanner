package model;

public class Installment {
    private int month;
    private double principalComponent;
    private double interestComponent;
    private double totalEmi;
    private double remainingBalance;

    public Installment(int month, double principalComponent, double interestComponent, double totalEmi, double remainingBalance) {
        this.month = month;
        this.principalComponent = principalComponent;
        this.interestComponent = interestComponent;
        this.totalEmi = totalEmi;
        this.remainingBalance = remainingBalance;
    }

    // Getters
    public int getMonth() {
        return month;
    }

    public double getPrincipalComponent() {
        return principalComponent;
    }

    public double getInterestComponent() {
        return interestComponent;
    }

    public double getTotalEmi() {
        return totalEmi;
    }

    public double getRemainingBalance() {
        return remainingBalance;
    }
}