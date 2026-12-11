package Java.JAVA_DSA;

// Find the largest among three numbers
import java.util.Scanner;

/**
 * ============================================================================
 * LARGEST OF THREE NUMBERS: COMPOUND LOGICAL AND (&&) CONDITIONS
 * ============================================================================
 * 1. Direct Compound Condition Approach (Largest_1):
 *    Tests each candidate directly against the other two using the Logical AND
 *    operator ('&&') inside an 'if / else-if / else' ladder:
 *      - 'if (a >= b && a >= c)'      -> 'a' is the largest
 *      - 'else if (b >= a && b >= c)' -> 'b' is the largest
 *      - 'else'                       -> 'c' is the largest by elimination
 * 2. Why '>=' Matters Over '>':
 *    Using greater-than-or-equal ('>=') guarantees correct results even when
 *    two or all three inputs are equal (e.g., 10, 10, 5).
 * 3. Time & Space Complexity: O(1) time and O(1) auxiliary space.
 * ============================================================================
 */
public class _007Q2_LargestNum {

    // ------------------------------------------------------------------------
    // A. COMPOUND IF / ELSE-IF / ELSE FUNCTION (VOID PRINT VERSION)
    // ------------------------------------------------------------------------
    // Creating the custom function
    public static void Largest_1(int a, int b, int c) {
        if (a >= b && a >= c) {
            System.out.println(a + " is the Largest Number");
        } else if (b >= a && b >= c) {
            System.out.println(b + " is the Largest Number"); // Fixed minor typo ("Numbert" -> "Number")
        } else {
            System.out.println(c + " is the Largest Number");
        }
    }

    // ------------------------------------------------------------------------
    // B. COUNTERPART HELPER: VALUE-RETURNING FUNCTION (int)
    // ------------------------------------------------------------------------
    // Returning 'int' instead of printing directly lets main() reuse the result.
    public static int getLargest(int a, int b, int c) {
        if (a >= b && a >= c) {
            return a;
        } else if (b >= a && b >= c) {
            return b;
        } else {
            return c;
        }
    }

    // ------------------------------------------------------------------------
    // MAIN METHOD: USER INPUT & EXECUTION
    // ------------------------------------------------------------------------
    // main function
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("--- 1. Enter Three Integers ---");
        System.out.print("Enter the first number: ");
        int a = input.nextInt();

        System.out.print("Enter the Second number: ");
        int b = input.nextInt();

        System.out.print("Enter the third number: ");
        int c = input.nextInt();

        System.out.println("\n--- 2. Largest Number Result ---");
        Largest_1(a, b, c);
        System.out.println("Returned value via getLargest(): " + getLargest(a, b, c));

        input.close();
    }
}

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Why '>=' Is Mandatory Instead of Strict '>' When Handling Ties:
 *    Suppose the user enters a = 10, b = 10, c = 5:
 *      - With '>=' (your code): '10 >= 10 && 10 >= 5' is TRUE -> prints 10.
 *      - With strict '>': '10 > 10' is FALSE and '10 > 10' is FALSE, so both
 *        'if' and 'else if' fail and execution falls into 'else', falsely
 *        printing '5 is the Largest Number'!
 *
 * 2. Chained Comparisons Like 'a >= b >= c' Do NOT Compile in Java:
 *    Unlike Python, Java does not allow writing 'if (a >= b >= c)'. Because
 *    'a >= b' evaluates to a 'boolean' (true/false), comparing 'boolean >= int'
 *    causes a compilation error ("bad operand types for binary operator '>='").
 *    Always separate comparisons with '&&'.
 *
 * 3. Scalability Note (3 Numbers vs. N Numbers):
 *    Compound '&&' ladders work cleanly for 2 or 3 variables, but become hard
 *    to maintain for 4+ numbers—use the running-max pattern ('max = a; if (b > max)...')
 *    seen in _007Q3_LargestNum.java when comparing many values.
 * ============================================================================
 */