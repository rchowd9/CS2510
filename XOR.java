public class XORSimulation {
    public static void main(String[] args) {
        // Example inputs
        int a = 10; // binary: 1010
        int b = 6;  // binary: 0110

        // Perform XOR operation
        int result = a ^ b;

        // Display results
        System.out.println("Number A (decimal): " + a + "  (binary: " + binary(a) + ")");
        System.out.println("Number B (decimal): " + b + "  (binary: " + binary(b) + ")");
        System.out.println("XOR Result (decimal): " + result + "  (binary: " + binary(result) + ")");
    }

    // Helper method to print binary representation
    public static String binary(int num) {
        return Integer.toBinaryString(num);
    }
}
