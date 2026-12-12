package futurevalue;

import java.util.Scanner;
import java.text.NumberFormat;
import java.util.LinkedList;
import java.util.Collections;

/**
 * Provides a console-based application for calculating
 * the future value of monthly investments.
 */
public class FutureValueApp {

    /**
     * Collects investment information, displays calculation
     * results, and allows the user to repeat the process.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
    	
    	// Store all investment calculations
    	LinkedList<FutureValue> calculations = new LinkedList<>();

        Scanner sc = new Scanner(System.in);
        NumberFormat currency = NumberFormat.getCurrencyInstance();
        
        NumberFormat percent = NumberFormat.getPercentInstance();
        percent.setMinimumFractionDigits(1);
        percent.setMaximumFractionDigits(1);

        System.out.println("Future Value Calculator");
        System.out.println();

        String choice = "y";

        while (choice.equalsIgnoreCase("y")) {

            // Collect investment information
            System.out.print("Enter monthly investment: ");
            double monthlyInvestment = Double.parseDouble(sc.nextLine());

            System.out.print("Enter annual interest rate: ");
            double annualInterestRate = Double.parseDouble(sc.nextLine());

            System.out.print("Enter number of years: ");
            int years = Integer.parseInt(sc.nextLine());

            // Create an investment calculation object
            FutureValue investment = new FutureValue(
                    monthlyInvestment, annualInterestRate, years);

            // Display the calculated result
            System.out.println("Future value: " +
                    currency.format(investment.getFutureValue()));
            
            // Store the completed calculation
            calculations.add(investment);

            // Determine whether to perform another calculation
            System.out.print("\nContinue? (y/n): ");
            choice = sc.nextLine().trim();

            System.out.println();
        }
        
        // Sort calculations by future value in ascending order
        Collections.sort(calculations);
        
        // Display all stored investment calculations
        System.out.println("ALL CALCULATIONS");
        System.out.println();

        System.out.printf("%-12s %-8s %-8s %15s%n",
                "Inv/Mo.", "Rate", "Years", "Future Value");

        // Traverse the linked list
        for (FutureValue calculation : calculations) {

            System.out.printf("%-12s %-8s %-8d %15s%n",
                    currency.format(calculation.getMonthlyInvestment()),
                    percent.format(calculation.getAnnualInterestRate() / 100),
                    calculation.getYears(),
                    currency.format(calculation.getFutureValue()));
        }

        System.out.println();
        
        sc.close();

        System.out.println("Bye!");
    }
}