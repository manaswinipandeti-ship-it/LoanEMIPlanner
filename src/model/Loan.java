package model;

import java.util.ArrayList;
import java.util.List;


public abstract class Loan {
    protected double principal;
    protected double rate;
    protected int tenureMonths;
    protected double emi;
    protected List<Installment> installments;
    protected List<Prepayment> prepayments;
   

    public Loan(double principal, double rate, int tenureMonths) {
        this.principal = principal;
        this.rate = rate;
        this.tenureMonths = tenureMonths;
        this.installments = new ArrayList<>();
        this.prepayments = new ArrayList<>();
        calculateEMI();
    }

    public abstract void calculateEMI();

    public void addPrepayment(Prepayment prepayment) {
        prepayments.add(prepayment);
    }

    public List<Installment> getInstallments() {
        return installments;
    }

    public List<Prepayment> getPrepayments() {
        return prepayments;
    }

    // Getters and Setters for service package
    public double getPrincipal() {
        return principal;
    }

    public double getRate() {
        return rate;
    }

    public int getTenureMonths() {
        return tenureMonths;
    }

    public double getEmi() {
        return emi;
    }

    public void setEmi(double emi) {
        this.emi = emi;
    }
    
    
}
