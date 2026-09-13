public class Java18_BreakContinue {
    public static void main(String[] args) {
        // Break is used to exit a loop prematurely when a certain condition is met.
        for (int i = 0; i < 10; i++) {
            if (i == 5) {
                break; // Exit the loop when i is 5
            }
            System.out.println("Break Loop: " + i);
        }

        // Continue is used to skip the current iteration of a loop and continue with
        // the next iteration.
        for (int j = 0; j < 10; j++) {
            if (j % 2 == 0) {
                continue; // Skip even numbers
            }
            System.out.println("Continue Loop: " + j);

            // Skip odd numbers
            for (int k = 0; k < 10; k++) {
                if (k % 2 != 0) {
                    continue; // Skip odd numbers
                }
                System.out.println("Continue Loop (Even Numbers): " + k);
            }
        }
    }
}
