package service;

import model.Installment;
import model.Loan;
import model.Prepayment;

import java.util.List;

public class ScheduleGenerator {

    public static void generateSchedule(Loan loan) {
        double balance = loan.getPrincipal();
        double monthlyRate = loan.getRate() / 12 / 100;
        int month = 1;

        List<Prepayment> prepayments = loan.getPrepayments();

        while (balance > 0.01 && month <= loan.getTenureMonths()) {
            double interest = balance * monthlyRate;
            double principalComponent = loan.getEmi() - interest;

            // Apply prepayment if any
            for (Prepayment p : prepayments) {
                if (p.getMonth() == month) {
                    principalComponent += p.getAmount();
                }
            }

            if (principalComponent > balance) {
                principalComponent = balance;
            }

            balance -= principalComponent;
            double totalEmi = principalComponent + interest;

            Installment installment = new Installment(month, principalComponent, interest, totalEmi, balance);
            loan.getInstallments().add(installment);

            month++;
        }
    }
}
