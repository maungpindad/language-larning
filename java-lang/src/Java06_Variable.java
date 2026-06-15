public class Java06_Variable {
    public static void main(String[] args) {
        /*
         * A variable in Java is a container that holds a value. It has a name, a data
         * type, and a value. Variables are used to store and manipulate data in a
         * program. Here are some examples of how to declare and use variables in Java:
         */

        // Declaring and initializing an integer variable
        int age = 25;
        System.out.println("Age: " + age);

        // Declaring and initializing a double variable
        double price = 19.99;
        System.out.println("Price: " + price);

        // Declaring and initializing a boolean variable
        boolean isJavaFun = true;
        System.out.println("Is Java fun? " + isJavaFun);

        // Declaring and initializing a char variable
        char grade = 'A';
        System.out.println("Grade: " + grade);

        // Declaring and initializing a String variable
        String name = "Alice";
        System.out.println("Name: " + name);

        // You can also declare a variable without initializing it and assign a value
        // later
        int score;
        score = 90;
        System.out.println("Score: " + score);

        // Variables can be reassigned to new values
        age = 30;
        System.out.println("Updated Age: " + age);

        // Var is a special type of variable that can hold any type of data. It is
        // available in Java 10 and later versions.
        var city = "New York";
        System.out.println("City: " + city);

        // Final variables are constants that cannot be reassigned after they are
        // initialized
        final double PI = 3.14159;
        System.out.println("Value of PI: " + PI);
    }
}
