package Java.JAVA_DSA;

import java.util.Scanner;

/**
 * ============================================================================
 * FINDING THE LARGEST OF THREE NUMBERS: RUNNING-MAX, IF-ELSE & Math.max()
 * ============================================================================
 * 1. Approach 1 — Running Maximum Pattern (Largest_2):
 *    Assume the first number 'a' is the maximum ('int max = a;'), then compare
 *    it sequentially against 'b' and 'c' using independent 'if' statements.
 *    - Works for ALL integers (positive, zero, and negative) and scales easily
 *      to N numbers or arrays.
 * 2. Approach 2 — Pairwise Branching (Largest_3):
 *    Compare 'a > b' first using 'if-else' to pick the larger of the first two,
 *    then compare that winner against 'c'.
 * 3. Approach 3 — Built-in Math.max() Nesting (Largest_4):
 *    Uses 'Math.max(a, Math.max(b, c))' from 'java.lang.Math' (automatically
 *    imported in every Java file) for concise, readable code.
 * 4. Time & Space Complexity: O(1) time (at most 2 comparisons) and O(1) space.
 * ============================================================================
 */
public class _007Q3_LargestNum {

    // ------------------------------------------------------------------------
    // A. RUNNING MAXIMUM PATTERN (VOID PRINT VERSION)
    // ------------------------------------------------------------------------
    public static void Largest_2(int a, int b, int c) {
        int max = a;

        if (b > max) {
            max = b;
        }
        if (c > max) {
            max = c;
        }

        System.out.println(max + " is the largest number");
    }

    // or

    // ------------------------------------------------------------------------
    // B. PAIRWISE IF-ELSE COMPARISON (RETURNS INT)
    // ------------------------------------------------------------------------
    public static int Largest_3(int a, int b, int c) {
        int max = 0;

        if (a > b) {
            max = a;
        } else {
            max = b;
        }
        if (c > max) {
            max = c;
        }
        return max; // As return type is int in function declaration
    }

    // or

    // ------------------------------------------------------------------------
    // C. BUILT-IN Math.max() NESTING (CONCISE & IDIOMATIC)
    // ------------------------------------------------------------------------
    // Using built-in function
    public static int Largest_4(int a, int b, int c) {
        int max = Math.max(a, Math.max(b, c)); // Math.max() is a built-in function to find the maximum of two numbers
        return max;
    }

    // ------------------------------------------------------------------------
    // D. COUNTERPART HELPER: SMALLEST OF THREE NUMBERS USING Math.min()
    // ------------------------------------------------------------------------
    public static int Smallest(int a, int b, int c) {
        return Math.min(a, Math.min(b, c));
    }

    // ------------------------------------------------------------------------
    // MAIN METHOD: USER INPUT & EXECUTION
    // ------------------------------------------------------------------------
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("--- 1. Enter Three Integers ---");
        System.out.print("Enter the first number: ");
        int a = input.nextInt();

        System.out.print("Enter the Second number: ");
        int b = input.nextInt();

        System.out.print("Enter the third number: ");
        int c = input.nextInt();

        System.out.println("\n--- 2. Largest Number Results (All 3 Approaches) ---");
        Largest_2(a, b, c);
        System.out.println(Largest_3(a, b, c) + " is the largest number");
        System.out.println(Largest_4(a, b, c) + " is the largest number");

        System.out.println("\n--- 3. Smallest Number Result (Counterpart) ---");
        System.out.println(Smallest(a, b, c) + " is the smallest number");

        input.close();
    }
}

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Why 'if (c > max)' Must Be a Separate 'if' (NOT 'else if') in Largest_2:
 *    In Largest_2:
 *        int max = a;
 *        if (b > max) { max = b; }
 *        if (c > max) { max = c; } // MUST be a separate 'if'!
 *    If you accidentally wrote 'else if (c > max)' and input a = 10, b = 20, c = 30,
 *    'b > max' (20 > 10) would execute and SKIP checking 'c > max', returning 20!
 *
 * 2. Why 'int max = a;' Beats 'int max = 0;':
 *    In Largest_3, 'max = 0' gets immediately overwritten by either 'a' or 'b',
 *    so negative numbers still work. However, if you ever initialize 'max = 0'
 *    and compare against 'a', 'b', 'c' directly, all-negative inputs like (-5, -2, -9)
 *    will falsely return 0! Always start with 'max = a'.
 *
 * 3. Equal Numbers (Ties like 10, 10, 5):
 *    All three methods above handle duplicate/tied numbers accurately because
 *    '>' leaves 'max' at the tied highest value.
 * ============================================================================
 */