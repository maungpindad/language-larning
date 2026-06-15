public class Java14_TernaryOperator {
    public static void main(String[] args) {
        // Ternary operator is a shorthand for an if-else statement. It takes three
        // operands: a condition, a value if the condition is true, and a value if the
        // condition is false.
        int a = 10;
        int b = 20;

        // Using ternary operator to find the maximum of two numbers
        int max = (a > b) ? a : b;

        System.out.println("The maximum of " + a + " and " + b + " is: " + max);

        // Using ternary operator to check if a grade is passing or failing
        int grade = 85;
        String result = (grade >= 60) ? "Passing" : "Failing";
        System.out.println("The grade " + grade + " is: " + result);
    }
}
