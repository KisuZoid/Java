package Java.JAVA_DSA;

import java.util.Arrays;

/**
 * ============================================================================
 * RECURSIVE PATTERN PRINTING (INVERTED & NORMAL TRIANGLE) & CALL STACK UNWINDING
 * ============================================================================
 * 1. Replacing Nested Loops with Two Arguments (r, c):
 *    - 'r' tracks the current row countdown (from N down to 1).
 *    - 'c' tracks the current column counter within row 'r' (from 0 up to r - 1).
 *    - Base Condition: When 'r == 0', all rows have been processed -> return.
 * 2. Pre-Recursive Print vs. Post-Recursive Print (Stack Unwinding Magic):
 *    - triangle1 (Print BEFORE recursive call): Prints '*' and newlines while
 *      pushing calls onto the Stack -> produces an INVERTED triangle (4 -> 3 -> 2 -> 1).
 *    - triangle2 (Print AFTER recursive call): Pushes all calls onto the Stack
 *      first, then prints '*' and newlines as calls pop off in reverse order ->
 *      produces an UPRIGHT triangle (1 -> 2 -> 3 -> 4)!
 * 3. Direct Connection to Recursive Bubble Sort (Counterpart):
 *    - Notice how '(r, c)' visits every pair exactly like Bubble Sort's outer
 *      pass 'r' and inner index 'c'—making Recursive Bubble Sort identical in structure!
 * 4. Time & Space Complexity: O(N^2) time and O(N^2) maximum call stack depth
 *    (since each column increment adds a stack frame before 'r' decrements).
 * ============================================================================
 */
public class _038_Q3_Pattern {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. INVERTED TRIANGLE (PRINT BEFORE RECURSIVE CALL)
        // --------------------------------------------------------------------
        System.out.println("--- 1. triangle1: Inverted Triangle (Pre-Recursive Print) ---");
        triangle1(4, 0);

        // --------------------------------------------------------------------
        // 2. UPRIGHT TRIANGLE (PRINT AFTER RECURSIVE CALL ON STACK UNWIND)
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. triangle2: Upright Triangle (Post-Recursive Print) ---");
        triangle2(4, 0);
        System.out.println();

        // --------------------------------------------------------------------
        // 3. RECURSIVE BUBBLE SORT USING IDENTICAL (r, c) PATTERN (COUNTERPART)
        // --------------------------------------------------------------------
        System.out.println("\n--- 3. Recursive Bubble Sort (Same (r, c) Structure) ---");
        int[] arr = {4, 3, 2, 1};
        bubbleRecursive(arr, arr.length - 1, 0);
        System.out.println("Sorted array: " + Arrays.toString(arr));
    }

    // ------------------------------------------------------------------------
    // A. INVERTED RIGHT TRIANGLE (PRINTS WHILE PUSHING ONTO CALL STACK)
    // ------------------------------------------------------------------------
    static void triangle1(int r, int c) {
        if (r == 0) {
            return;
        }
        if (c < r) {
            System.out.print("*");
            triangle1(r, c + 1);
        } else {
            System.out.println();
            triangle1(r - 1, 0);
        }
    }

    // ------------------------------------------------------------------------
    // B. UPRIGHT RIGHT TRIANGLE (PRINTS WHILE UNWINDING FROM CALL STACK)
    // ------------------------------------------------------------------------
    static void triangle2(int r, int c) {
        if (r == 0) {
            return;
        }
        if (c < r) {
            triangle2(r, c + 1);
            System.out.print("*");
        } else {
            triangle2(r - 1, 0);
            System.out.println();
        }
    }

    // ------------------------------------------------------------------------
    // C. COUNTERPART: RECURSIVE BUBBLE SORT USING EXACT SAME (r, c) STRUCTURE
    // ------------------------------------------------------------------------
    static void bubbleRecursive(int[] arr, int r, int c) {
        if (r == 0) {
            return;
        }
        if (c < r) {
            if (arr[c] > arr[c + 1]) {
                int temp = arr[c];
                arr[c] = arr[c + 1];
                arr[c + 1] = temp;
            }
            bubbleRecursive(arr, r, c + 1);
        } else {
            bubbleRecursive(arr, r - 1, 0);
        }
    }
}

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Why triangle2 Prints a Blank Line at the Top and No Trailing Newline at Bottom:
 *    In triangle1, the final call 'triangle1(1, 1)' hits the 'else' branch and
 *    prints a trailing newline at the very bottom. When triangle2 reverses the
 *    exact same execution trace on Stack unwind, that trailing newline becomes
 *    a leading blank line at the top, and the final row ('****') finishes without
 *    a newline—which is why adding 'System.out.println();' after 'triangle2(4, 0)'
 *    keeps subsequent console output on a fresh line.
 *
 * 2. StackOverflowError for Large 'N' (O(N^2) Call Stack Depth):
 *    Because every single star '*' is a separate recursive function call on the
 *    Stack (1 + 2 + ... + N = N(N + 1)/2 frames), passing a large value like
 *    'triangle1(200, 0)' creates ~20,100 nested stack frames and can throw
 *    StackOverflowError! Always prefer nested loops for large pattern sizes.
 *
 * 3. Resetting Column 'c' to 0 on New Row ('triangle1(r - 1, 0)'):
 *    In the 'else' branch, make sure you pass '0' (NOT 'c') as the second
 *    argument so the next row starts printing from column 0 again.
 * ============================================================================
 */