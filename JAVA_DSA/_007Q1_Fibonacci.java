package Java.JAVA_DSA;

import java.util.Scanner;

/**
 * ============================================================================
 * FIBONACCI SEQUENCE: ITERATIVE (TWO-POINTER) VS. RECURSIVE APPROACHES
 * ============================================================================
 * 1. Fibonacci Definition: A sequence where each number is the sum of the two
 *    preceding ones, starting from F(0) = 0 and F(1) = 1:
 *      Index (n):  0, 1, 2, 3, 4, 5, 6,  7,  8, ...
 *      Value    :  0, 1, 1, 2, 3, 5, 8, 13, 21, ...
 * 2. Iterative Approach (fibonacci_normal):
 *    Tracks the last two Fibonacci values ('a' and 'b') and shifts them forward
 *    in a loop.
 *    - Time Complexity : O(N) linear time.
 *    - Auxiliary Space : O(1) constant space.
 * 3. Recursive Approach (fibonacci_recurssive):
 *    Directly mirrors the recurrence relation F(n) = F(n - 1) + F(n - 2) with
 *    base cases F(0) = 0 and F(1) = 1.
 *    - Time Complexity : O(2^N) exponential time (recomputes overlapping subproblems).
 *    - Auxiliary Space : O(N) recursion call stack depth.
 * ============================================================================
 */
// Fibonacci series
public class _007Q1_Fibonacci {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. READING NTH FIBONACCI INDEX & RUNNING ITERATIVE + RECURSIVE
        // --------------------------------------------------------------------
        Scanner in = new Scanner(System.in);
        System.out.print("Enter N (0-indexed Fibonacci position): ");
        int n = in.nextInt();
        int fib;

        // Normal (Iterative)
        System.out.println("\n--- 1. Iterative Method Output ---");
        fib = fibonacci_normal(n);

        // Recursion
        System.out.println("\n--- 2. Recursive Method Output ---");
        fib = fibonacci_recurssive(n);
        System.err.println(fib);

        // --------------------------------------------------------------------
        // 3. PRINTING THE ENTIRE FIBONACCI SERIES UP TO N TERMS (COUNTERPART)
        // --------------------------------------------------------------------
        System.out.println("\n--- 3. Full Fibonacci Series (First " + n + " Terms) ---");
        printFibonacciSeries(n);

        in.close();
    }

    // ------------------------------------------------------------------------
    // A. ITERATIVE NTH FIBONACCI -> O(N) TIME, O(1) SPACE
    // ------------------------------------------------------------------------
    // Nth fibonacci using normal method
    public static int fibonacci_normal(int n) {
        if (n <= 0) {
            System.out.println(0); // Guard for n = 0 so F(0) prints 0 instead of 1
            return 0;
        }

        int a = 0;
        int b = 1;

        while (n >= 2) {
            int temp = b;
            b = a + b;
            a = temp;
            n--;
        }
        System.out.println(b);
        return b; // Returning 'b' (instead of hardcoded 0) lets callers use 'fib' directly
    }

    // ------------------------------------------------------------------------
    // B. RECURSIVE NTH FIBONACCI -> O(2^N) TIME, O(N) CALL STACK SPACE
    // ------------------------------------------------------------------------
    public static int fibonacci_recurssive(int n) {
        // Nth fibonacci using recursion
        if (n == 1) {
            return 1;
        } else if (n <= 0) {
            return 0;
        } else {
            return (fibonacci_recurssive(n - 1) + fibonacci_recurssive(n - 2));
        }
    }

    // ------------------------------------------------------------------------
    // C. COUNTERPART HELPER: PRINT FULL FIBONACCI SERIES (0, 1, 1, 2, 3, ...)
    // ------------------------------------------------------------------------
    public static void printFibonacciSeries(int count) {
        int a = 0, b = 1;
        for (int i = 0; i < count; i++) {
            System.out.print(a + " ");
            int next = a + b;
            a = b;
            b = next;
        }
        System.out.println();
    }
}

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Base Case n = 0 in fibonacci_normal(int n):
 *    Without 'if (n <= 0)', passing 'n = 0' skips 'while (n >= 2)' and prints
 *    'b' (which was initialized to 1) instead of F(0) = 0!
 *
 * 2. Exponential Slowdown & StackOverflowError in Plain Recursion:
 *    'fibonacci_recurssive(n)' has O(2^N) time complexity—for n = 45 it makes
 *    over 2 billion recursive calls and freezes for several seconds, and passing
 *    a negative number (without 'n <= 0') causes infinite recursion and crashes
 *    with StackOverflowError. Use Iteration or Memoization (DP) for large N.
 *
 * 3. Integer Overflow After F(46):
 *    Fibonacci numbers grow exponentially: F(46) = 1,836,311,903 fits in a
 *    32-bit 'int', while F(47) = 2,971,215,073 overflows Integer.MAX_VALUE.
 *    Use 'long' when computing Fibonacci values beyond index 46.
 * ============================================================================
 */