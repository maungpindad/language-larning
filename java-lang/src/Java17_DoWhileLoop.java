public class Java17_DoWhileLoop {
    public static void main(String[] args) {
        // Do-While Loop is similar to the while loop, but it guarantees that the
        // body of the loop will be executed at least once, even if the condition is
        // false.
        int i = 1; // Initialization
        do {
            System.out.println(i); // Body of the loop
            i++; // Increment
        } while (i <= 5); // Condition

        // In this example, the loop will print the numbers from 1 to 5. Even if we set
        // i to a value greater than 5, the loop will execute at least once before
        // checking the condition. For example:
        int j = 10; // Initialization
        do {
            System.out.println(j); // Body of the loop
            j++; // Increment
        } while (j <= 5); // Condition
    }
}
