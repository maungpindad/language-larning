public class Java22_MethodReturnValue {

    // Method return value is the value that a method gives back after it has
    // finished executing. It is specified in the method signature and can be of any
    // data type, including void (which means the method does not return a value).
    // The return value can be used in expressions, assigned to variables, or passed
    // as arguments to other methods.

    public static void main(String[] args) {
        var a = 100;
        var b = 10;

        // Using the subtract method and storing the result in a variable
        var subtractResult = subtract(a, b);
        System.out.println("The result of subtraction is: " + subtractResult);

        // Or directly using the method call in a print statement
        System.out.println(subtract(1200, 882));

        // Using the count method with different operators
        System.out.println("Addition: " + count(10, "+", 5)); // Output: 15
        System.out.println("Subtraction: " + count(10, "-", 5)); // Output: 5
        System.out.println("Multiplication: " + count(10, "*", 5)); // Output: 50
        System.out.println("Invalid operator: " + count(10, "/", 5)); // Output: 0
    }

    static int subtract(int a, int b) {
        var result = a - b;
        return result;
    }

    static int count(int value1, String operator, int value2) {
        switch (operator) {
            case "+":
                return value1 + value2;
            case "-":
                return value1 - value2;
            case "*":
                return value1 * value2;
            case "/":
                if (value2 != 0) {
                    return value1 / value2;
                } else {
                    System.out.println("Error: Division by zero");
                    return 0; // Return 0 or handle as needed
                }
            default:
                return 0;

        }
    }
}