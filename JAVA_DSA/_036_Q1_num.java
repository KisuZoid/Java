package Java.JAVA_DSA;

/**
 * ============================================================================
 * LEVEL-1 RECURSION ON NUMBERS: PRINTING, FACTORIAL, DIGITS, REVERSE & ZEROS
 * ============================================================================
 * 1. Call Stack Ordering (Before vs. After Recursive Call):
 * - Print BEFORE call ('funcN') : Prints N -> 1 while pushing onto Stack.
 * - Print AFTER call ('func1') : Prints 1 -> N while unwinding from Stack.
 * - Print BEFORE & AFTER ('funcBoth'): Prints N -> 1 -> 1 -> N.
 * 2. Post-Decrement (n--) vs. Pre-Decrement (--n) in Recursion:
 * - Passing 'n--' passes 'n' FIRST and decrements afterward—causing an
 * infinite recursion loop (StackOverflowError) because 'n' never changes!
 * - Always pass 'n - 1' or '--n' (subtracts before passing).
 * 3. Helper Function Pattern (Passing Accumulator State Down & Returning Up):
 * - Instead of relying on external 'static' variables (like 'sum' or 'count',
 * which retain old values across calls), create a private 'helper(n, acc)'
 * method that passes updated state down and bubbles the base-case result
 * all the way back up to the original caller.
 * 4. Time & Space Complexity: Digit-based methods run in O(D) = O(log10 N)
 * time and O(log10 N) recursion stack space; 1..N methods run in O(N).
 * ============================================================================
 */
public class _036_Q1_num {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. PRINTING ORDER: 1 TO N, N TO 1 & BOTH DIRECTIONS
        // --------------------------------------------------------------------
        System.out.println("--- 1. Print 1 to N (func1) ---");
        func1(3);

        System.out.println("\n--- 2. Print N to 1 (funcN) ---");
        funcN(3);

        System.out.println("\n--- 3. Print N to 1 & 1 to N (funcBoth) ---");
        funcBoth(3);

        // --------------------------------------------------------------------
        // 2. FACTORIAL, SUM OF N, SUM OF DIGITS & PRODUCT OF DIGITS
        // --------------------------------------------------------------------
        System.out.println("\n--- 4. Factorial, Sum & Digit Math ---");
        System.out.println("Factorial of 5:         " + factorial(5));
        System.out.println("Sum of 1..10:           " + sum(10));
        System.out.println("Sum of digits (706):    " + sumOfDigits(706));
        System.out.println("Product of digits (25): " + productOfDigits(25));

        // --------------------------------------------------------------------
        // 3. REVERSING A NUMBER (3 APPROACHES) & PALINDROME CHECK
        // --------------------------------------------------------------------
        System.out.println("\n--- 5. Reverse Number & Palindrome Check ---");
        System.out.print("rev(13542) print-only:  ");
        rev(13542);

        System.out.print("rev2(13542) static sum: ");
        rev2(13542);

        System.out.println("rev3(13542) helper:     " + rev3(13542));
        System.out.println("Is 303 palindrome?      " + palin(303));

        // --------------------------------------------------------------------
        // 4. COUNTING ZEROS (STATIC VARIABLE VS. HELPER ACCUMULATOR PATTERN)
        // --------------------------------------------------------------------
        System.out.println("\n--- 6. Count Zeros (Static vs. Helper Pattern) ---");
        System.out.print("zeros(1023500030) static:     ");
        zeros(1023500030);
        System.out.println("countZero(1023500030) helper: " + countZero(1023500030));

        // --------------------------------------------------------------------
        // 5. STEPS TO REDUCE TO ZERO (COUNTERPART USING SAME HELPER PATTERN)
        // --------------------------------------------------------------------
        System.out.println("\n--- 7. LeetCode 1342: Steps to Reduce 14 to Zero ---");
        System.out.println("Steps for 14: " + numberOfSteps(14));
    }

    // Concept: n-- vs. --n
    /*
     * n-- => pass the value of n first, then subtract (causes StackOverflowError in
     * recursion!)
     * --n => subtract first, then pass
     */

    // ------------------------------------------------------------------------
    // A. PRINT N TO 1 (PRE-RECURSIVE PRINT)
    // ------------------------------------------------------------------------
    // N to 1
    static void funcN(int n) {
        if (n == 0) {
            return;
        }
        System.out.println(n);
        funcN(n - 1);
    }

    // ------------------------------------------------------------------------
    // B. PRINT 1 TO N (POST-RECURSIVE PRINT ON STACK UNWIND)
    // ------------------------------------------------------------------------
    // 1 to N
    static void func1(int n) {
        if (n == 0) {
            return;
        }

        func1(n - 1);
        System.out.println(n);
    }

    // ------------------------------------------------------------------------
    // C. PRINT N TO 1 AND 1 TO N
    // ------------------------------------------------------------------------
    static void funcBoth(int n) {
        if (n == 0) {
            return;
        }
        System.out.println(n);
        funcBoth(n - 1);
        System.out.println(n);
    }

    // ------------------------------------------------------------------------
    // D. FACTORIAL OF N (n!)
    // ------------------------------------------------------------------------
    static int factorial(int n) {
        if (n == 1 || n == 0) {
            return 1;
        }

        return n * factorial(n - 1);
    }

    // ------------------------------------------------------------------------
    // E. SUM OF FIRST N NATURAL NUMBERS (1 + 2 + ... + N)
    // ------------------------------------------------------------------------
    static int sum(int n) {
        if (n <= 1) {
            return n;
        }
        return n + sum(n - 1);
    }

    // ------------------------------------------------------------------------
    // F. SUM OF DIGITS & PRODUCT OF DIGITS
    // ------------------------------------------------------------------------
    static int sumOfDigits(long n) {
        /*
         * N = 1324
         * N / 10 = 132
         * N % 10 = 4
         */

        if (n / 10 == 0) {
            return (int) (n % 10);
        }

        return (int) ((n % 10) + sumOfDigits(n / 10));
    }

    static int productOfDigits(long n) {
        /*
         * N = 1324
         * N / 10 = 132
         * N % 10 = 4
         */

        if (n / 10 == 0) {
            return (int) (n % 10);
        }

        return (int) ((n % 10) * productOfDigits(n / 10));
    }

    // ------------------------------------------------------------------------
    // G. REVERSE A NUMBER (WAY 1: PRINT DIGITS, WAY 2: STATIC SUM, WAY 3: HELPER)
    // ------------------------------------------------------------------------
    // Reverse the number (Way 1: prints digits directly)
    static int rev(int n) {
        if (n / 10 == 0) {
            System.out.println(n % 10);
            return n % 10;
        }
        System.out.print(n % 10);
        return rev(n / 10);
    }

    // Way 2: Accumulating into an external static variable
    static int sum = 0;

    static int rev2(int n) {
        if (n / 10 == 0) {
            System.out.println(sum * 10 + n % 10);
            return n % 10;
        }
        int rem = n % 10;
        sum = sum * 10 + rem;
        return rev2(n / 10);
    }

    // Way 3: Pure recursion using a helper function with extra argument 'digits'
    static int rev3(int n) {
        // Sometimes we might need additional variables in the argument; in that case,
        // make another helper function.
        if (n == 0) {
            return 0;
        }
        int digits = (int) (Math.log10(n)) + 1;
        return helper(n, digits);
    }

    private static int helper(int n, int digits) {
        if (n % 10 == n) {
            return n;
        }
        int rem = n % 10;
        return rem * (int) (Math.pow(10, digits - 1)) + helper(n / 10, digits - 1);
    }

    // ------------------------------------------------------------------------
    // H. NUMERIC PALINDROME CHECK
    // ------------------------------------------------------------------------
    // Palindrome
    static boolean palin(int n) {
        return n == rev3(n);
    }

    // ------------------------------------------------------------------------
    // I. COUNT ZEROS IN A NUMBER (STATIC COUNT VS. HELPER ACCUMULATOR PATTERN)
    // ------------------------------------------------------------------------
    // Count 0's (Way 1: static variable)
    static int count = 0;

    static void zeros(int n) {
        if (n % 10 == n) {
            if (n == 0) {
                count++;
            }
            System.out.println(count);
            return;
        }
        int rem = n % 10;
        if (rem == 0) {
            count++;
        }
        zeros(n / 10);
    }

    // Important concept of count (Way 2: clean pure helper function)
    static int countZero(int n) {
        if (n == 0) {
            return 1; // Special case: 0 itself has one zero digit
        }
        return helperZero(n, 0);
    }

    // Special pattern: how to pass a value down into deeper calls and return the
    // final value straight back up
    private static int helperZero(int n, int c) {
        if (n == 0) {
            return c;
        }
        int rem = n % 10;
        if (rem == 0) {
            return helperZero(n / 10, c + 1);
        }
        return helperZero(n / 10, c);
    }

    // ------------------------------------------------------------------------
    // J. COUNTERPART EXAMPLE: LEETCODE 1342 (STEPS TO REDUCE NUMBER TO ZERO)
    // ------------------------------------------------------------------------
    // Uses the exact same 'helper(n, steps)' accumulator pattern as countZero!
    static int numberOfSteps(int num) {
        return helperSteps(num, 0);
    }

    private static int helperSteps(int num, int steps) {
        if (num == 0) {
            return steps;
        }
        if (num % 2 == 0) {
            return helperSteps(num / 2, steps + 1);
        }
        return helperSteps(num - 1, steps + 1);
    }
}
/*
 * •
 * ============================================================================
 * • CAUTION / COMMON PITFALLS:
 * •
 * ============================================================================
 * •
 * 1. Never Pass 'n--' Into a Recursive Call:
 * • Writing 'funcN(n--);' passes the CURRENT value of 'n' to the next frame
 * • before decrementing it—so 'funcN(3)' calls 'funcN(3)' endlessly until the
 * • JVM crashes with java.lang.StackOverflowError! Always use 'n - 1' or '--n'.
 * •
 * 2. Why Helper Functions (rev3 / countZero) Beat Static Variables (rev2 /
 * zeros):
 * • Because 'static int sum' and 'static int count' live at the class level,
 * • calling 'rev2(123)' a second time in the same program will start with 'sum'
 * • still holding the leftover value from 'rev2(13542)' unless manually reset
 * • to 0! Passing state as a helper parameter ('helperZero(n, 0)') makes every
 * • call completely independent and bug-free.
 * •
 * 3. Operator Precedence in '(int) n % 10':
 * • Type-cast '(int)' has higher precedence than '%', so '(int) n % 10' casts
 * • 'n' to int FIRST and then computes '% 10'. For a 'long' larger than
 * • Integer.MAX_VALUE, '(int) n' overflows before '% 10' runs! Always wrap
 * • parentheses around the modulo first: '(int) (n % 10)'.
 * •
 * ============================================================================
 */