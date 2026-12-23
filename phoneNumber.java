import java.util.Scanner;

public class PhoneNumberFormatter {

    // Method to validate that input is exactly 10 digits
    private static boolean isValidPhoneNumber(String input) {
        return input != null && input.matches("\\d{10}");
    }

    // Method to format phone number as (XXX) XXX-XXXX
    private static String formatPhoneNumber(String digits) {
        return String.format("(%s) %s-%s",
                digits.substring(0, 3),
                digits.substring(3, 6),
                digits.substring(6));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String phoneNumber;

        System.out.print("Enter a 10-digit phone number: ");
        phoneNumber = scanner.nextLine().trim();

        // Validate input
        if (!isValidPhoneNumber(phoneNumber)) {
            System.out.println("Invalid input. Please enter exactly 10 digits.");
            scanner.close();
            return;
        }

        // Format and display
        String formatted = formatPhoneNumber(phoneNumber);
        System.out.println("Formatted phone number: " + formatted);

        scanner.close();
    }
}
