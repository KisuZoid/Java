package Java.JAVA_DSA;

import java.util.Scanner;

/**
 * ============================================================================
 * FUNCTIONS WITH SCANNER INPUT, PARAMETERS & RETURN VALUES
 * ============================================================================
 * 1. Passing Scanner as a Parameter: Reuses a single Scanner(System.in) instance
 *    created in main() across helper methods without risking stream closure.
 * 2. Local Scanner Inside a Method: Creates a Scanner directly inside a helper
 *    method when that method manages its own console input independently.
 * 3. Parameterized Methods with Return Types: Accept input arguments (int a, int b),
 *    compute a result, and pass it back to the caller via 'return'.
 * 4. Defensive Validation: Guarding against invalid inputs (such as division by
 *    zero: b != 0) before performing arithmetic operations.
 * ============================================================================
 */
public class _008_Function2 {

    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. PASSING SCANNER FROM MAIN() TO A HELPER METHOD
        // --------------------------------------------------------------------
        System.out.println("--- 1. Passing Scanner to Function ---");
        Scanner in = new Scanner(System.in);
        Greeting(in); // One way to use input in function: passing Scanner created inside main()

        // --------------------------------------------------------------------
        // 2. CREATING SCANNER INSIDE ANOTHER METHOD
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Calculator Function (Local Scanner) ---");
        Calculator(); // Another way to use input in function: creating Scanner inside another function

        in.close();
    }

    // ------------------------------------------------------------------------
    // A. VOID METHOD ACCEPTING SCANNER REFERENCE
    // ------------------------------------------------------------------------
    static void Greeting(Scanner in) {
        System.out.print("What is your name: ");
        String name = in.nextLine();

        System.out.println("Hello " + name);
    }

    // ------------------------------------------------------------------------
    // B. VOID METHOD MANAGING ITS OWN SCANNER & CALLING ARITHMETIC HELPERS
    // ------------------------------------------------------------------------
    static void Calculator() {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter 1st Number: ");
        int first_num = in.nextInt();

        System.out.print("Enter 2nd Number: ");
        int second_num = in.nextInt();

        System.out.println("Sum: " + add(first_num, second_num));
        System.out.println("Subtraction: " + subtract(first_num, second_num));
        System.out.println("Multiplication: " + multiply(first_num, second_num));
        System.out.println("Division: " + divide(first_num, second_num));
        System.out.println("Modulo: " + modulo(first_num, second_num));
        in.close();
    }

    // ------------------------------------------------------------------------
    // C. PARAMETERIZED METHODS WITH RETURN TYPES
    // ------------------------------------------------------------------------
    // Parameterized function: function with parameters and return type.
    static int add(int a, int b) {
        return a + b;
    }

    static int subtract(int a, int b) {
        return a - b;
    }

    static int multiply(int a, int b) {
        return a * b;
    }

    static int divide(int a, int b) {
        if (b != 0) {
            return a / b;
        } else {
            System.out.println("Invalid b (cannot divide by zero)");
            return 0;
        }
    }

    static int modulo(int a, int b) {
        if (b != 0) {
            return a % b;
        } else {
            System.out.println("Invalid b (cannot modulo by zero)");
            return 0;
        }
    }

    // ------------------------------------------------------------------------
    // D. RETURNING INPUT DIRECTLY FROM A HELPER METHOD (COUNTERPART EXAMPLE)
    // ------------------------------------------------------------------------
    // Reads input using the shared Scanner and returns the formatted String to caller.
    static String readFormattedUser(Scanner in) {
        System.out.print("Enter role: ");
        String role = in.next();
        return "Role assigned: " + role;
    }
}

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Closing a Local Scanner Closes System.in Globally:
 *    In Calculator(), calling 'in.close()' closes the underlying System.in stream
 *    for the ENTIRE JVM—not just that method! If main() tries to read any more
 *    input after Calculator() finishes, it will throw NoSuchElementException.
 *    Best Practice: Create ONE Scanner(System.in) in main(), pass it to helper
 *    methods, and close it only once at the very end of main().
 *
 * 2. Modulo (%) by Zero Throws ArithmeticException:
 *    Just like integer division (a / 0), evaluating (a % 0) crashes at runtime
 *    with java.lang.ArithmeticException: / by zero unless guarded by 'if (b != 0)'.
 *
 * 3. Integer Division Truncation:
 *    Because divide(int a, int b) returns 'int', inputs like 5 and 2 return 2
 *    (truncating .5). Use 'double' parameters and return type if decimal precision
 *    is needed.
 * ============================================================================
 */