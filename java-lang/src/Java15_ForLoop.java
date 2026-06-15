public class Java15_ForLoop {
    public static void main(String[] args) {
        /*
         * For Loop: A for loop is a control flow statement that allows code to be
         * executed repeatedly based on a given boolean condition. It consists of three
         * parts: initialization, condition, and increment/decrement.
         */

        /*
         * Example of a for loop that prints numbers from 1 to 10
         * Initialization: int i = 1; (starts the loop with i equal to 1)
         * Condition: i <= 10; (the loop continues as long as i is less than or equal to
         * 10)
         * Increment: i++ (after each iteration, i is incremented by 1)
         * The loop will print the numbers 1 through 10, each on a new line
         */
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }
    }
}
