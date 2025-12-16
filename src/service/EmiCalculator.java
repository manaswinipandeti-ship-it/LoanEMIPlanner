package service;

import model.Loan;

public class EmiCalculator {

    public static void calculateEMI(Loan loan) {
        double P = loan.getPrincipal();
        double r = loan.getRate() / 12 / 100;
        
        
        int n = loan.getTenureMonths();

        double emi = (P * r * Math.pow(1 + r, n)) / (Math.pow(1 + r, n) - 1);
        loan.setEmi(emi);
    }
}
