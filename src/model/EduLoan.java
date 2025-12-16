package model;

public class EduLoan extends Loan {

    public EduLoan(double principal, double rate, int tenureMonths) {
        super(principal, rate, tenureMonths);
    }

    @Override
    public void calculateEMI() {
        double P = getPrincipal();
        double r = getRate() / 12 / 100;
        int n = getTenureMonths();

        double emi = (P * r * Math.pow(1 + r, n)) / (Math.pow(1 + r, n) - 1);
        setEmi(emi);
    }
}
