import java.util.Scanner;

public class SeasonFinder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Prompt the user for input
        System.out.print("Enter the temperature as a whole number: ");
        int temperature = scanner.nextInt();

        // Determine the season based on temperature
        if (temperature > 110 || temperature < -5) {
            System.out.println("The temperature entered is outside the valid range.");
        } else if (temperature >= 90) {
            System.out.println("It is probably summer.");
        } else if (temperature >= 70 && temperature < 90) {
            System.out.println("It is probably spring.");
        } else if (temperature >= 50 && temperature < 70) {
            System.out.println("It is probably fall.");
        } else if (temperature < 50 && temperature >= -5) {
            System.out.println("It is probably winter.");
        }

        // Close the scanner
        scanner.close();
    }
}
