public class Java21_MethodParameter {
    // Method parameters are variables that are declared in the method signature and
    // are used to pass values to the method when it is called.

    public static void main(String[] args) {
        identity("John Doe", 30);
    }

    static void identity(String name, int age) {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}
