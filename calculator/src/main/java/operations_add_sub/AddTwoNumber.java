package operations_add_sub;

/**
 * Main Class: sample example of Java code [cite: 42]
 */
public class AddTwoNumber {
    // Method to add two integers [cite: 45]
    public int add(int a, int b) {
        return a + b; // [cite: 46]
    }

    // Method to subtract two integers [cite: 47]
    public int subtract(int b, int c) {
        return b - c; // [cite: 48]
    }

    public static void main(String[] args) {
        AddTwoNumber calc = new AddTwoNumber(); // [cite: 50]
        int result1 = calc.add(2, 3); // [cite: 51]
        int result2 = calc.subtract(2, 3); // [cite: 52]
        System.out.println("Result: " + result1); // [cite: 53]
        System.out.println("Result: " + result2); // [cite: 54]
    }
}