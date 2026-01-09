// Class definition
class Calculator {
    // Method to add two numbers
    int add(int a, int b) {
        return a + b;
    }

    // Method to subtract two numbers
    int subtract(int a, int b) {
        return a - b;
    }
}

public class ClassMechanismExample {
    public static void main(String[] args) {
        // Create an object of Calculator
        Calculator calc = new Calculator();

        // Invoke methods and display results
        System.out.println("Sum: " + calc.add(5, 3));        // Output: Sum: 8
        System.out.println("Difference: " + calc.subtract(5, 3)); // Output: Difference: 2
    }
}
