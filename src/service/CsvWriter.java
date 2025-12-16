package service;

import model.Installment;
import model.Loan;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class CsvWriter {

    // Change the path to your Desktop or any folder you want
	private static final String AMORTIZATION_FILE = "amortization.csv";
	private static final String SAVINGS_FILE = "savings.txt";


    public static void writeAmortization(Loan loan) {
        try (FileWriter writer = new FileWriter(AMORTIZATION_FILE)) {
            writer.append("Month,Principal,Interest,EMI,Balance\n");
            List<Installment> installments = loan.getInstallments();

            for (Installment ins : installments) {
                writer.append(ins.getMonth() + "," +
                        String.format("%.2f", ins.getPrincipalComponent()) + "," +
                        String.format("%.2f", ins.getInterestComponent()) + "," +
                        String.format("%.2f", ins.getTotalEmi()) + "," +
                        String.format("%.2f", ins.getRemainingBalance()) + "\n");
            }

            System.out.println("Amortization CSV saved at: " + AMORTIZATION_FILE);

        } catch (IOException e) {
            System.out.println("Error writing amortization.csv");
            e.printStackTrace();
        }
    }

    public static void writeSavings(Loan loan) {
        double totalInterest = loan.getInstallments().stream()
                .mapToDouble(Installment::getInterestComponent).sum();
        double originalInterest = (loan.getEmi() * loan.getTenureMonths()) - loan.getPrincipal();
        double interestSaved = originalInterest - totalInterest;
        int monthsReduced = loan.getTenureMonths() - loan.getInstallments().size();

        try (FileWriter writer = new FileWriter(SAVINGS_FILE)) {
            writer.write("Interest Saved: " + String.format("%.2f", interestSaved) + "\n");
            writer.write("Tenure Reduced (Months): " + monthsReduced + "\n");

            System.out.println("Savings TXT saved at: " + SAVINGS_FILE);

        } catch (IOException e) {
            System.out.println("Error writing savings.txt");
            e.printStackTrace();
        }
    }
}