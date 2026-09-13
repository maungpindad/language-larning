public class Java13_SwtitchStatement {

    public static void main(String[] args) {
        /*
         * The switch statement in Java is a control flow statement that allows you to
         * execute a block of code based on the value of a variable or expression. The
         * syntax of a switch statement is as follows:
         * switch (expression) {
         * case value1:
         * block of code to be executed if expression equals value1
         * break;
         * case value2:
         * block of code to be executed if expression equals value2
         * break;
         * ...
         * default:
         * block of code to be executed if expression does not match any case
         * }
         */

        // Example of a switch statement
        int day = 3;
        String dayName;
        switch (day) {
            case 1:
                dayName = "Monday";
                break;
            case 2:
                dayName = "Tuesday";
                break;
            case 3:
                dayName = "Wednesday";
                break;
            case 4:
                dayName = "Thursday";
                break;
            case 5:
                dayName = "Friday";
                break;
            case 6:
                dayName = "Saturday";
                break;
            case 7:
                dayName = "Sunday";
                break;
            default:
                dayName = "Invalid day";
        }
        System.out.println("The day is: " + dayName);

        // In Java 13 and later, you can use the enhanced switch statement, which allows
        // for more concise syntax and the ability to return values directly from the
        // switch expression. Here's an example of the enhanced switch statement:
        var grade = "A";

        switch (grade) {
            case "A" -> System.out.println("You're the best!");
            case "B", "C" -> System.out.println("You're good enough");
            case "D" -> {
                System.out.println("You're not good enough");
                System.out.println("You need to work harder");
            }
            default -> {
                System.out.println("You're ewww");
            }
        }

        // Yield is used to return a value from a switch expression. Here's an example:
        String mybelief = "right";

        String politicalBelief = switch (mybelief) {
            case "right" -> "You are a nazi and hitler is your idol, Heil Hitler";
            case "left" -> "You are a communist and your kiss stalin as*. Best regards from the gulag";
            case "center" -> "You are a centrist and you are a coward";
            default -> "You are a centrist";
        };

        System.out.println("Your political belief is: " + politicalBelief);
    }
}