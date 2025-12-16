package app;

import model.*;
import service.*;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Loan loan = null;

        System.out.println("=== Loan EMI Planner & Prepayment Simulator ===");

        while (true) {
            System.out.print("Enter command: ");
            String[] input = sc.nextLine().split(" ");

            if (input.length == 0) continue;

            switch (input[0].toLowerCase()) {
                case "plan":
                    if (input.length < 4) {
                        System.out.println("Usage: plan <principal> <rate> <months>");
                        break;
                    }
                    double amount = Double.parseDouble(input[1]);
                    double rate = Double.parseDouble(input[2]);
                    int months = Integer.parseInt(input[3]);
                    // Example: default HomeLoan, can modify to choose type
                    loan = new HomeLoan(amount, rate, months);
                    EmiCalculator.calculateEMI(loan);
                    ScheduleGenerator.generateSchedule(loan);
                    System.out.println("Loan planned with EMI: " + String.format("%.2f", loan.getEmi()));
                    break;

                case "add-prepayment":
                    if (loan == null) {
                        System.out.println("Plan loan first!");
                        break;
                    }
                    if (input.length < 3) {
                        System.out.println("Usage: add-prepayment <month> <amount>");
                        break;
                    }
                    int month = Integer.parseInt(input[1]);
                    double preAmount = Double.parseDouble(input[2]);
                    loan.addPrepayment(new Prepayment(month, preAmount));
                    // regenerate schedule after prepayment
                    loan.getInstallments().clear();
                    ScheduleGenerator.generateSchedule(loan);
                    System.out.println("Prepayment added for month " + month);
                    break;

                case "export":
                    if (loan == null) {
                        System.out.println("Plan loan first!");
                        break;
                    }
                    CsvWriter.writeAmortization(loan);
                    CsvWriter.writeSavings(loan);
                    System.out.println("Export completed. Check Desktop for files.");
                    break;

                case "exit":
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid command!");
            }
        }
    }
}
