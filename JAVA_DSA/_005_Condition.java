package Java.JAVA_DSA;

/**
 * ============================================================================
 * CONDITIONAL STATEMENTS & OPERATORS IN JAVA
 * ============================================================================
 * 1. if / else-if / else: Evaluates boolean expressions sequentially to branch
 *    program execution based on one or more conditions.
 * 2. switch statement: Multi-way branch statement that matches a variable's
 *    value against discrete 'case' constants (supports byte, short, char, int,
 *    String, Enum, and their wrapper classes).
 * 3. Ternary Operator (? :): Compact single-line shorthand for simple if-else
 *    assignments.
 * 4. Operators: Comparison (==, !=, <, >, <=, >=), Logical (&&, ||, !), and
 *    Bitwise (&, |, ^, ~).
 * ============================================================================
 */
public class _005_Condition {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. IF / ELSE-IF / ELSE STATEMENT
        // --------------------------------------------------------------------
        /*
        if-else statement syntax:
            if (condition == true) {
                // perform code
            } else {
                // perform code
            }
        */
        System.out.println("--- 1. If-Else Statement Output ---");
        int age = 18;

        if (age < 18) {
            System.out.println("You are a minor.");
        } else if (age == 18) {
            System.out.println("You are exactly 18 years old.");
        } else {
            System.out.println("You are an adult.");
        }

        // --------------------------------------------------------------------
        // 2. CLASSIC SWITCH STATEMENT
        // --------------------------------------------------------------------
        /*
        switch statement syntax:
            switch (variable) {
                case value1:
                    // perform code
                    break;

                case value2:
                    // perform code
                    break;

                default:
                    // perform code
            }
        */
        System.out.println("\n--- 2. Switch Statement Output ---");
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
                break;
        }
        System.out.println("Day " + day + " is " + dayName);

        // --------------------------------------------------------------------
        // 3. TERNARY OPERATOR & ENHANCED SWITCH (COUNTERPART EXAMPLES)
        // --------------------------------------------------------------------
        System.out.println("\n--- 3. Ternary & Enhanced Switch Output ---");

        // Ternary Operator: condition ? valueIfTrue : valueIfFalse
        String status = (age >= 18) ? "Eligible to vote" : "Not eligible";
        System.out.println("Ternary check: " + status);

        // Modern Rule Switch (Java 14+): No 'break' needed, zero fall-through risk
        String dayType = switch (day) {
            case 1, 2, 3, 4, 5 -> "Weekday";
            case 6, 7 -> "Weekend";
            default -> "Invalid day";
        };
        System.out.println("Day " + day + " type: " + dayType);
    }
}

/*
 * ============================================================================
 * PERSONAL CONDITIONAL & OPERATOR NOTES (PRESERVED):
 * ============================================================================
 * Conditional Statements in Java:
 *
 * 1. if-else statement: Used to execute a block of code among two or more alternatives.
 * 2. switch statement: Used to execute one block of code among many alternatives.
 *
 * break statement: Used to exit a loop or switch statement.
 *
 * ==============================
 * LOGICAL OPERATORS
 * ==============================
 *
 * &&  (Logical AND)
 * true && true   -> true
 * true && false  -> false
 *
 * Example:
 * int a = 10, b = 20;
 * if (a > 5 && b > 15) {
 *     System.out.println("Both conditions are true");
 * }
 *
 * ||  (Logical OR)
 * true || false  -> true
 * false || false -> false
 *
 * Example:
 * if (a > 15 || b > 15) {
 *     System.out.println("At least one condition is true");
 * }
 *
 * !   (Logical NOT)
 * !true  -> false
 * !false -> true
 *
 * Example:
 * boolean isJavaFun = true;
 * if (!isJavaFun) {
 *     System.out.println("Java is not fun");
 * }
 *
 * ==============================
 * BITWISE OPERATORS
 * ==============================
 *
 * &   (Bitwise AND)
 * 5 & 3 -> 1
 * 0101
 * & 0011
 * ----
 * 0001
 *
 * Example:
 * int x = 5, y = 3;
 * System.out.println(x & y);
 *
 * |   (Bitwise OR)
 * 5 | 3 -> 7
 *
 * Example:
 * System.out.println(x | y);
 *
 * ^   (Bitwise XOR)
 * 5 ^ 3 -> 6
 *
 * Example:
 * System.out.println(x ^ y);
 *
 * ~   (Bitwise NOT)
 * ~5 -> -6
 *
 * Example:
 * System.out.println(~x);
 *
 * ==============================
 * COMPARISON (RELATIONAL) OPERATORS
 * ==============================
 *
 * ==  (Equal to)                a == b
 * !=  (Not equal to)            a != b
 * >   (Greater than)            a > b
 * <   (Less than)               a < b
 * >=  (Greater than or equal to) a >= b
 * <=  (Less than or equal to)    a <= b
 *
 * Example:
 * if (a != b) {
 *     System.out.println("a is not equal to b");
 * }
 * ============================================================================
 */

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Switch Fall-Through Bug:
 *    In a classic switch statement, forgetting 'break;' causes execution to
 *    "fall through" into the next case block even if that case doesn't match.
 *
 * 2. Assignment (=) vs. Comparison (==) in if():
 *    Writing 'if (x = 5)' causes a compilation error in Java for numbers, EXCEPT
 *    for booleans! Writing 'if (flag = true)' accidentally assigns true to flag
 *    and always enters the if-block. Always use '==' (or simply 'if (flag)').
 *
 * 3. Comparing Strings with == vs .equals():
 *    '==' checks whether two String references point to the exact same object in
 *    memory, NOT whether their text is identical. Always use 'str1.equals(str2)'
 *    when comparing Strings inside if-else statements.
 *
 * 4. Logical (&&, ||) vs. Bitwise (&, |) Short-Circuiting:
 *    '&&' and '||' short-circuit (stop evaluating the right side as soon as the
 *    outcome is known), whereas '&' and '|' always evaluate both sides.
 * ============================================================================
 */