import java.util.Scanner;

public class QuadraticRoots {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read coefficients from the user
        System.out.print("Enter coefficient a: ");
        double a = sc.nextDouble();
        System.out.print("Enter coefficient b: ");
        double b = sc.nextDouble();
        System.out.print("Enter coefficient c: ");
        double c = sc.nextDouble();

        // Calculate discriminant
        double discriminant = b * b - 4 * a * c;

        if (discriminant > 0) {
            // Two distinct real roots
            double root1 = (-b + Math.sqrt(discriminant)) / (2 * a);
            double root2 = (-b - Math.sqrt(discriminant)) / (2 * a);
            System.out.printf("Root 1 = %.2f and Root 2 = %.2f%n", root1, root2);
        } else if (discriminant == 0) {
            // One real repeated root
            double root = -b / (2 * a);
            System.out.printf("Root = %.2f (repeated)%n", root);
        } else {
            // Complex conjugate roots
            double realPart = -b / (2 * a);
            double imagPart = Math.sqrt(-discriminant) / (2 * a);
            System.out.printf("Root 1 = %.2f + %.2fi%n", realPart, imagPart);
            System.out.printf("Root 2 = %.2f - %.2fi%n", realPart, imagPart);
        }

        sc.close();
    }
}
