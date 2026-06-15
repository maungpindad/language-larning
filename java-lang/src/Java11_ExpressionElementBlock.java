import java.sql.Date;

public class Java11_ExpressionElementBlock {
    public static void main(String[] args) {
        // Expression in java is a construct made up of variables, operators, and method
        // invocations that are evaluated to produce a single value.
        // An expression can be as simple as a single variable or a literal value, or it
        // can be more complex, involving multiple variables and operators.
        // Example of a simple expression
        int a = 5;
        int b = 10;
        int sum = a + b; // This is an expression that evaluates to 15

        // Statement in java is a complete unit of execution. It can be a declaration,
        // an assignment, a method call, or a control flow statement. A statement can
        // consist of one or more
        // expressions, but it must end with a semicolon.
        // Example of a statement
        int x = 20; // This is a statement that declares a variable and assigns it a value
        System.out.println(x); // This is a statement that calls a method to print
        x++; // This is a statement that increments the value of x by 1
        Date date = new Date(System.currentTimeMillis()); // This is a statement that creates a new Date object

        // Block in java is a group of statements enclosed in curly braces {}. A block
        // can be used to define the body of a method, a loop, or a conditional
        // statement. Blocks are used to group related statements together and to
        // control the scope of variables.
        // Example of a block
        {
            int y = 30; // This variable is only accessible within this block
            System.out.println(y); // This statement is part of the block
        }
    }
}
