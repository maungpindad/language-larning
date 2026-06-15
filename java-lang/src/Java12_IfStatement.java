public class Java12_IfStatement {
    public static void main(String[] args) {
        /*
         * The if statement in Java is a control flow statement that allows you to
         * execute a block of code only if a specified condition is true. The syntax of
         * an if statement is as follows:
         * if (condition) {
         * block of code to be executed if the condition is true
         * }
         */

        // Example of an if statement
        int number = 10;
        if (number > 0) {
            System.out.println("The number is positive.");
        }

        /*
         * You can also use an else statement to specify a block of code to be executed
         * if the condition is false. The syntax of an else statement is as follows:
         * if (condition) {
         * block of code to be executed if the condition is true
         * } else {
         * block of code to be executed if the condition is false
         * }
         */

        // Example of an if-else statement
        int age = 18;
        if (age >= 18) {
            System.out.println("You are an adult.");
        } else {
            System.out.println("You are a minor.");
        }

        /*
         * You can also use an else-if statement to specify multiple conditions. The
         * syntax of an else-if statement is as follows:
         * if (condition1) {
         * block of code to be executed if condition1 is true
         * } else if (condition2) {
         * block of code to be executed if condition2 is true
         * } else {
         * block of code to be executed if both conditions are false
         * }
         */

        // Example of an if-else-if statement
        int score = 85;
        if (score >= 90) {
            System.out.println("Grade: A");
        } else if (score >= 80) {
            System.out.println("Grade: B");
        } else {
            System.out.println("Grade: C");
        }
    }
}
