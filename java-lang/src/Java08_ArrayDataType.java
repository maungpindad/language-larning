public class Java08_ArrayDataType {
    public static void main(String[] args) {
        /*
         * Arrays are used to store multiple values in a single variable, instead of
         * declaring separate variables for each value.
         */

        // To declare an array, define the variable type with square brackets:
        String[] cars = { "Volvo", "BMW", "Ford", "Mazda" };

        // You can also make an array with size only, and add elements later:
        String[] tank = new String[3];
        tank[0] = "T-34";
        tank[1] = "Leopard 2";
        tank[2] = "M1 Abrams";
        System.out.println(tank[0]); // Outputs T-34

        // To access an array element, refer to the index number:
        System.out.println(cars[0]); // Outputs Volvo
        System.out.println(cars[1]); // Outputs BMW
        System.out.println(cars[2]); // Outputs Ford
        System.out.println(cars[3]); // Outputs Mazda

        // You can also change an array element:
        cars[0] = "Opel";
        System.out.println(cars[0]); // Outputs Opel

        // The length of an array can be found with the length property:
        System.out.println(tank.length); // Outputs 3

        // Multidimensional Arrays
        int[][] myNumbers = { { 1, 2, 3, 4 }, { 5, 6, 7 } };
        System.out.println(myNumbers[0][0]); // Outputs 1
        System.out.println(myNumbers[0][1]); // Outputs 2
        System.out.println(myNumbers[1][0]); // Outputs 5

    }
}
