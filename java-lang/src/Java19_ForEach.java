public class Java19_ForEach {
    public static void main(String[] args) {
        // For-each loop (enhanced for loop) is used to iterate over elements of an
        // array or a collection.

        // Old way of iterating over an array using a traditional for loop
        int[] oldNumbers = { 1, 2, 3, 4, 5 };
        System.out.println("Traditional For Loop:");
        for (int i = 0; i < oldNumbers.length; i++) {
            System.out.println(oldNumbers[i]);
        }

        // Example of using for-each loop with an array of integers
        int[] numbers = { 1, 2, 3, 4, 5 };
        System.out.println("For-each Loop:");
        for (int number : numbers) {
            System.out.println(number);
        }

        String[] fruits = { "Apple", "Banana", "Cherry" };
        System.out.println("\nFor-each Loop with Strings:");
        for (String fruit : fruits) {
            System.out.println(fruit);
        }
    }
}
