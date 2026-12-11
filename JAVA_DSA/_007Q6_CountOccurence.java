package Java.JAVA_DSA;

/**
 * ============================================================================
 * COUNTING DIGIT OCCURRENCES IN A NUMBER USING MODULO (%) & DIVISION (/)
 * ============================================================================
 * 1. Core Digit-Extraction Pattern:
 *    - 'n % 10' extracts the rightmost (units) digit of 'n'.
 *    - 'n / 10' removes the rightmost digit via integer division truncation.
 * 2. Algorithm Flow: Repeat while 'n > 0'—extract 'rem = n % 10', increment
 *    'count' if 'rem == targetDigit', and shrink 'n /= 10'.
 * 3. Time & Space Complexity:
 *    - Time Complexity : O(D) where D = number of digits (i.e., O(log10 N)).
 *    - Auxiliary Space : O(1) — uses only fixed integer variables.
 * ============================================================================
 */
// Find number of times some digit occurs using / and %.
public class _007Q6_CountOccurence {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. COUNTING OCCURRENCES OF DIGIT '7' IN 1285757879
        // --------------------------------------------------------------------
        System.out.println("--- 1. Counting Occurrences of Digit 7 ---");
        int n = 1285757879;
        // % 10 => last digit
        // / 10 => rest of the digits except last digit

        int count = 0;
        while (n > 0) {
            int rem = n % 10;
            if (rem == 7) {
                count++;
            }
            n /= 10;
        }
        System.out.println("Occurrences of 7: " + count);

        // --------------------------------------------------------------------
        // 2. REUSABLE HELPER FOR ANY DIGIT, ZERO & NEGATIVES (COUNTERPART)
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Reusable Helper & Edge Cases Output ---");
        System.out.println("Occurrences of 5 in 1285757879: " + countDigitOccurrences(1285757879L, 5));
        System.out.println("Occurrences of 0 in 0:          " + countDigitOccurrences(0, 0));
        System.out.println("Occurrences of 8 in -8088:      " + countDigitOccurrences(-8088, 8));
    }

    // ------------------------------------------------------------------------
    // A. REUSABLE DIGIT OCCURRENCE COUNTER (SUPPORTS 'long', ZERO & NEGATIVES)
    // ------------------------------------------------------------------------
    static int countDigitOccurrences(long num, int targetDigit) {
        if (targetDigit < 0 || targetDigit > 9) {
            return 0; // A single base-10 digit must be between 0 and 9
        }

        // Special case: if num is 0 and we are counting 0s, it appears once
        if (num == 0 && targetDigit == 0) {
            return 1;
        }

        // Normalize negative numbers so % 10 produces positive remainders
        if (num < 0) {
            num = -num;
        }

        int count = 0;
        while (num > 0) {
            int rem = (int) (num % 10);
            if (rem == targetDigit) {
                count++;
            }
            num /= 10;
        }
        return count;
    }
}

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Counting '0' When 'n == 0':
 *    With 'while (n > 0)', if 'n = 0' and you are searching for digit '0', the
 *    loop condition '0 > 0' is immediately false and returns 0 instead of 1.
 *    Always handle 'if (num == 0 && targetDigit == 0) return 1;' explicitly.
 *
 * 2. Negative Numbers Produce Negative Remainders in Java:
 *    In Java, '-175 % 10' evaluates to '-5' (not '+5'), and 'while (n > 0)'
 *    skips negative numbers altogether. Convert negative inputs to positive
 *    (or use 'while (n != 0)' with 'Math.abs(n % 10)').
 *
 * 3. Integer Overflow on Large Numbers (32-bit 'int' Max = 2,147,483,647):
 *    Your test number 1,285,757,879 fits inside a 32-bit 'int' (just under
 *    2.14 billion), but any 10-digit number starting with 3..9 (like 5285757879)
 *    will fail to compile unless stored as a 'long' with an 'L' suffix.
 * ============================================================================
 */