public class Java24_MethodOverloading {
    // Method Overloading: Same method name but different parameters (number, type,
    // or both)

    static void display(int a) {
        System.out.println("Method with one integer: " + a);
    }

    static void display(String s) {
        System.out.println("Method with one string: " + s);
    }

    static void display(int a, String s) {
        System.out.println("Method with integer and string: " + a + ", " + s);
    }

    public static void main(String[] args) {
        display(10); // Calls the method with one integer
        display("Hello"); // Calls the method with one string
        display(20, "World"); // Calls the method with integer and string
    }
}
