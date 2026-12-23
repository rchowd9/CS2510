import java.util.Scanner;
import java.text.NumberFormat;
import java.util.Locale;

public class MortgageCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final byte MONTHS_IN_YEAR = 12;
        final byte PERCENT = 100;

        // Input from user
        System.out.print("Enter Principal (loan amount): ");
        int principal = scanner.nextInt();

        System.out.print("Enter Annual Interest Rate (%): ");
        double annualInterestRate = scanner.nextDouble();

        System.out.print("Enter Loan Term (years): ");
        double years = scanner.nextDouble();

        // Calculate monthly rate and number of payments
        double monthlyInterestRate = annualInterestRate / MONTHS_IN_YEAR / PERCENT;
        int numberOfPayments = (int) (years * MONTHS_IN_YEAR);

        // Apply mortgage formula
        double mortgage = principal *
                (monthlyInterestRate * Math.pow(1 + monthlyInterestRate, numberOfPayments)) /
                (Math.pow(1 + monthlyInterestRate, numberOfPayments) - 1);

        // Format and display result
        String formattedMortgage = NumberFormat.getCurrencyInstance(Locale.US)
                .format(mortgage);
        System.out.println("Monthly Payment: " + formattedMortgage);

        scanner.close();
    }
}
