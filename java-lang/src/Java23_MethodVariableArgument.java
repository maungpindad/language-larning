public class Java23_MethodVariableArgument {
    /*
     * Method Variable Arguemnt (Varargs) is a feature in Java that allows a method
     * to accept a variable number of arguments. It is denoted by three dots (...)
     * followed by the parameter type. This feature is useful when you want to
     * create methods that can handle an arbitrary number of arguments without
     * needing to overload the method for different numbers of parameters.
     */

    // Example of a method that uses variable arguments
    static void invitation(String host, String... visitor) {
        System.out.println("Host: " + host);

        // Check if there are any visitors
        if (visitor.length == 0) {
            System.out.println("This is private party");
            return;
        }

        System.out.println("Visitors:");

        // Loop through the variable arguments and print each visitor
        for (String guest : visitor) {
            System.out.println("-" + guest);
        }
    }

    public static void main(String[] args) {
        invitation("Budi", "Agus", "Sari", "Rian");
        System.out.println(); // space line for better readability

        invitation("Ani", "Lia");
        System.out.println();

        invitation("Dedi");
    }

}
