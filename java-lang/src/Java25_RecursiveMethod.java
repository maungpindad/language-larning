public class Java25_RecursiveMethod {
    public static void main(String[] args) {
        System.out.println(factorial(5));
    }

    static int factorial(int value) {
        if (value == 0) {
            return 1;
        } else {
            return value * factorial(value - 1);
        }
    }
}
