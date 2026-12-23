import java.util.Scanner;

public class EnglishCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read inputs
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        String opStr = sc.next();
        char op = opStr.charAt(0);

        // Validate inputs
        if (num1 < 0 || num1 > 9 || num2 < 0 || num2 > 9) {
            System.out.println("Invalid number");
            return;
        }
        if (!isValidOperator(op)) {
            System.out.println("Invalid operator");
            return;
        }

        // Perform calculation
        double result;
        String description;

        switch (op) {
            case '+':
                result = num1 + num2;
                description = num1 + " plus " + num2 + " is " + result;
                break;
            case '-':
                result = num1 - num2;
                description = num1 + " minus " + num2 + " is " + result;
                break;
            case '*':
                result = num1 * num2;
                description = num1 + " multiplied by " + num2 + " is " + result;
                break;
            case '/':
                if (num2 == 0) {
                    System.out.println("Division by zero is not allowed");
                    return;
                }
                result = num1 / num2;
                description = num1 + " divided by " + num2 + " is " + result;
                break;
            case '^':
                result = Math.pow(num1, num2);
                description = num1 + " to the power " + num2 + " is " + result;
                break;
            default:
                System.out.println("Invalid operator");
                return;
        }

        System.out.println(description);
    }

    private static boolean isValidOperator(char op) {
        return op == '+' || op == '-' || op == '*' || op == '/' || op == '^';
    }
}
