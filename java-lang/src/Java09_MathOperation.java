public class Java09_MathOperation {
    public static void main(String[] args) {
        int a = 10;
        int b = 5;

        // Addition
        int sum = a + b;
        System.out.println("Sum: " + sum);

        // Subtraction
        int difference = a - b;
        System.out.println("Difference: " + difference);

        // Multiplication
        int product = a * b;
        System.out.println("Product: " + product);

        // Division
        int quotient = a / b;
        System.out.println("Quotient: " + quotient);

        // Modulus
        int remainder = a % b;
        System.out.println("Remainder: " + remainder);

        // Augmented Assignment
        a += b; // a = a + b
        System.out.println("After a += b, a: " + a);

        // Unary Operators
        int c = 5;
        System.out.println("c: " + c);
        System.out.println("++c: " + ++c); // Pre-increment
        System.out.println("c++: " + c++); // Post-increment
        System.out.println("c after post-increment: " + c);
    }
}
