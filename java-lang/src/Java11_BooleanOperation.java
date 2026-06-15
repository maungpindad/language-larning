public class Java11_BooleanOperation {
    public static void main(String[] args) {
        boolean a = true;
        boolean b = false;

        // Logical AND is true only if both operands are true
        boolean andResult = a && b; // false
        System.out.println("Logical AND (a && b): " + andResult);

        // Logical OR is true if at least one operand is true
        boolean orResult = a || b; // true
        System.out.println("Logical OR (a || b): " + orResult);

        // Logical NOT is true if the operand is false, and false if the operand is true
        boolean notA = !a; // false
        boolean notB = !b; // true
        System.out.println("Logical NOT (!a): " + notA);
        System.out.println("Logical NOT (!b): " + notB);
    }
}
