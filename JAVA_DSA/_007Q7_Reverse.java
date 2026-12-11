package Java.JAVA_DSA;

/**
 * ============================================================================
 * REVERSING AN INTEGER: STRING REVERSAL VS. MODULO & PLACE-VALUE ACCUMULATION
 * ============================================================================
 * 1. Approach 1 — String Reverse Loop:
 *    Converts the integer to a String via 'String.valueOf(num)' and iterates
 *    backward from 'length() - 1' down to 0, concatenating each character.
 * 2. Approach 2 — Modulo Digit Extraction into String:
 *    Extracts digits from right to left using 'num % 10' and appends them to a
 *    String while chopping the last digit via 'num /= 10'.
 * 3. Approach 3 — Pure Arithmetic Place-Value Method ('ans = ans * 10 + rem'):
 *    Builds the reversed number directly as an 'int' without String overhead
 *    by shifting previous digits left (* 10) and adding the extracted remainder.
 * 4. Time & Space Complexity:
 *    - Arithmetic approach: O(D) time (where D = number of digits, i.e., log10 N)
 *      and O(1) auxiliary space.
 *    - String concatenation inside a loop: O(D^2) time due to String immutability
 *      and O(D) space.
 * ============================================================================
 */
// Reverse the number
public class _007Q7_Reverse {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. APPROACH 1: REVERSING VIA STRING CONVERSION & BACKWARD LOOP
        // --------------------------------------------------------------------
        System.out.println("--- 1. String Backward Loop Approach ---");
        int num;
        String result1, result2;

        // Using Loops
        num = 12345;
        result1 = "";
        String x = String.valueOf(num);
        for (int i = x.length() - 1; i >= 0; i--) {
            result1 += x.charAt(i);
        }
        System.out.println("using Loop " + result1);

        // --------------------------------------------------------------------
        // 2. APPROACH 2: REVERSING VIA MODULO (%) INTO A STRING
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Modulo + String Concatenation Approach ---");
        // Using modulo
        num = 12345;
        result2 = "";
        while (num > 0) {
            result2 += num % 10;
            num /= 10;
        }
        System.out.println("using modulo " + result2);

        // --------------------------------------------------------------------
        // 3. APPROACH 3: PURE ARITHMETIC METHOD (ans = ans * 10 + rem)
        // --------------------------------------------------------------------
        System.out.println("\n--- 3. Arithmetic Place-Value Method (Optimal O(1) Space) ---");
        // Using modulo and answer method
        int ans = 0;
        num = 12345;
        while (num > 0) {
            int rem = num % 10;
            num /= 10;

            ans = ans * 10 + rem;
        }
        System.out.println("using answer " + ans);

        // --------------------------------------------------------------------
        // 4. NEGATIVE NUMBERS & OVERFLOW-SAFE REVERSE (COUNTERPART EXAMPLE)
        // --------------------------------------------------------------------
        System.out.println("\n--- 4. Negative & Overflow-Safe Reverse (LeetCode 7) ---");
        System.out.println("Reverse of -12345:      " + reverseSafe(-12345));
        System.out.println("Reverse of 1200:        " + reverseSafe(1200));
        System.out.println("Reverse of 1534236469:  " + reverseSafe(1534236469) + " (0 indicates 32-bit overflow)");
    }

    // ------------------------------------------------------------------------
    // A. OVERFLOW-SAFE & NEGATIVE-AWARE INTEGER REVERSE (COUNTERPART EXAMPLE)
    // ------------------------------------------------------------------------
    // Uses 'while (num != 0)' so negative numbers work naturally in Java
    // (because -123 % 10 == -3 and -123 / 10 == -12).
    static int reverseSafe(int num) {
        int ans = 0;
        while (num != 0) {
            int rem = num % 10;
            num /= 10;

            // Guard against 32-bit signed int overflow before multiplying by 10
            if (ans > Integer.MAX_VALUE / 10 || (ans == Integer.MAX_VALUE / 10 && rem > 7)) {
                return 0;
            }
            if (ans < Integer.MIN_VALUE / 10 || (ans == Integer.MIN_VALUE / 10 && rem < -8)) {
                return 0;
            }

            ans = ans * 10 + rem;
        }
        return ans;
    }
}

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Trailing Zeros Behavior (String vs. int):
 *    If 'num = 1200':
 *      - String methods (Approaches 1 & 2) preserve leading zeros: "0021".
 *      - Numeric method (Approach 3) drops leading zeros: 21 (standard math).
 *
 * 2. Negative Numbers Fail with 'while (num > 0)':
 *    For 'num = -123', 'while (num > 0)' skips the loop and returns 0, while
 *    the String backward loop produces "321-" (with '-' at the end!). Using
 *    'while (num != 0)' with 'ans = ans * 10 + rem' cleanly handles negatives
 *    because in Java '-123 % 10' evaluates to '-3'.
 *
 * 3. 32-Bit Signed Integer Overflow (e.g., 1534236469):
 *    Reversing a valid 32-bit int like 1,534,236,469 produces 9,646,324,351,
 *    which exceeds Integer.MAX_VALUE (2,147,483,647) and silently wraps into
 *    a garbage negative number unless checked before 'ans * 10 + rem'.
 *
 * 4. Destructive Mutation of 'num':
 *    'while (num > 0)' reduces 'num' to 0 by the end of the loop—so if you
 *    need to check for a Palindrome afterward (original == reversed), always
 *    save 'int original = num;' before starting the loop!
 * ============================================================================
 */