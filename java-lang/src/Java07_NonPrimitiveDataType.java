public class Java07_NonPrimitiveDataType {
    public static void main(String[] args) {
        /*
         * Non-primitive data types in Java are also known as reference types. They
         * include classes, interfaces, arrays, and enums. Non-primitive data types can
         * store multiple values and have methods to manipulate those values. Here are
         * some examples of non-primitive data types in Java:
         */

        // Declaring and initializing a String variable
        String name = "Alice";
        System.out.println("Name: " + name);

        // Wrapping primitive types in their corresponding wrapper classes
        Integer age = 25; // Wrapper class for int
        Double price = 19.99; // Wrapper class for double
        Boolean isJavaFun = true; // Wrapper class for boolean
        Character grade = 'A'; // Wrapper class for char

        System.out.println("Age: " + age);
        System.out.println("Price: " + price);
        System.out.println("Is Java fun? " + isJavaFun);
        System.out.println("Grade: " + grade);

        // Unboxing: Converting wrapper class objects back to primitive types
        int agePrimitive = age; // Unboxing Integer to int
        double pricePrimitive = price; // Unboxing Double to double
        boolean isJavaFunPrimitive = isJavaFun; // Unboxing Boolean to boolean
        char gradePrimitive = grade; // Unboxing Character to char

        // Boxing: Converting primitive types to their corresponding wrapper class
        // objects
        Integer ageBoxed = agePrimitive; // Boxing int to Integer
        Double priceBoxed = pricePrimitive; // Boxing double to Double
        Boolean isJavaFunBoxed = isJavaFunPrimitive; // Boxing boolean to Boolean
        Character gradeBoxed = gradePrimitive; // Boxing char to Character

        System.out.println("Boxed Age: " + ageBoxed);
        System.out.println("Boxed Price: " + priceBoxed);
        System.out.println("Boxed Is Java fun? " + isJavaFunBoxed);
        System.out.println("Boxed Grade: " + gradeBoxed);

        // Convertting non-primitive data types to other primitive data types
        int priceInt = price.intValue(); // Converting Double to int
        short priceShort = price.shortValue(); // Converting Double to short
        long priceLong = price.longValue(); // Converting Double to long
        float priceFloat = price.floatValue(); // Converting Double to float

        System.out.println("Price as int: " + priceInt);
        System.out.println("Price as short: " + priceShort);
        System.out.println("Price as long: " + priceLong);
        System.out.println("Price as float: " + priceFloat);
    }
}