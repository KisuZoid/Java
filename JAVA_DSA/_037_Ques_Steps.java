package Java.JAVA_DSA;

/**
 * ============================================================================
 * LEETCODE 1342: NUMBER OF STEPS TO REDUCE A NUMBER TO ZERO (RECURSION & BITWISE)
 * ============================================================================
 * 1. Problem Statement: Given a non-negative integer 'num', return the number of
 *    steps required to reduce it to 0:
 *      - If 'num' is even ('num % 2 == 0') -> divide by 2 ('num / 2').
 *      - If 'num' is odd  ('num % 2 != 0') -> subtract 1 ('num - 1').
 * 2. Helper Accumulator Recursion Pattern:
 *    - Passes the running step counter 'count' down into each recursive frame
 *      and returns 'count' directly when the base condition ('n == 0') is hit.
 *    - Example trace for n = 14:
 *      14 -> 7 -> 6 -> 3 -> 2 -> 1 -> 0  (6 steps total)
 * 3. Time & Space Complexity:
 *    - Recursive Helper : O(log N) time (halves at least every 2 steps) and
 *                         O(log N) recursion call stack space.
 *    - Iterative / Bitwise (Counterpart): O(log N) time and O(1) auxiliary space.
 * ============================================================================
 */
public class _037_Ques_Steps {
    // https://leetcode.com/problems/number-of-steps-to-reduce-a-number-to-zero/
    /*
     * Given an integer num, return the number of steps to reduce it to zero.
     *
     * In one step, if the current number is even, you have to divide it by 2,
     * otherwise, you have to subtract 1 from it.
     */

    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. RECURSIVE HELPER ACCUMULATOR APPROACH (YOUR APPROACH)
        // --------------------------------------------------------------------
        System.out.println("--- 1. Recursive Helper Steps Output ---");
        System.out.println("Steps to reduce 14 to 0 (Recursive): " + steps(14));
        System.out.println("Steps to reduce 8 to 0 (Recursive):  " + steps(8));
        System.out.println("Steps to reduce 0 to 0 (Edge Case):  " + steps(0));

        // --------------------------------------------------------------------
        // 2. ITERATIVE O(1) SPACE APPROACH (COUNTERPART EXAMPLE)
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Iterative O(1) Space Output ---");
        System.out.println("Steps to reduce 14 to 0 (Iterative): " + stepsIterative(14));
    }

    // ------------------------------------------------------------------------
    // A. ENTRY METHOD & PRIVATE HELPER WITH ACCUMULATOR -> O(log N) TIME & SPACE
    // ------------------------------------------------------------------------
    static int steps(int n) {
        if (n < 0) {
            return -1; // Guard against negative numbers (problem specifies non-negative int)
        }
        return helper(n, 0);
    }

    private static int helper(int n, int count) {
        if (n == 0) {
            return count;
        }
        if (n % 2 == 0) {
            return helper(n / 2, count + 1);
        } else {
            return helper(n - 1, count + 1);
        }
    }

    // ------------------------------------------------------------------------
    // B. COUNTERPART APPROACH: ITERATIVE WHILE LOOP -> O(log N) TIME, O(1) SPACE
    // ------------------------------------------------------------------------
    static int stepsIterative(int n) {
        if (n < 0) {
            return -1;
        }
        int count = 0;
        while (n > 0) {
            if ((n & 1) == 0) { // Bitwise even check (equivalent to n % 2 == 0)
                n >>= 1;        // Bitwise right shift by 1 (equivalent to n /= 2)
            } else {
                n -= 1;
            }
            count++;
        }
        return count;
    }
}

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Always Pass 'count + 1' (Never 'count++') in Recursive Calls:
 *    Writing 'helper(n / 2, count++)' passes the UN-INCREMENTED value of 'count'
 *    to every recursive call, resulting in 0 steps every single time! Always use
 *    'count + 1' (or '++count').
 *
 * 2. Negative Input Guard ('n < 0'):
 *    If a negative number (e.g., -4) is passed to 'helper(-4, 0)', dividing by 2
 *    gives -4 -> -2 -> -1 -> -2 -> -1... oscillating forever until the JVM
 *    crashes with StackOverflowError. Guarding 'if (n < 0)' prevents infinite loops.
 *
 * 3. Why Time Complexity Is O(log N) (Not O(N)):
 *    Even when 'n' is odd, subtracting 1 guarantees the very next number is EVEN,
 *    so 'n' is divided by 2 at least once every two steps—taking at most
 *    2 * log2(N) steps total.
 * ============================================================================
 */