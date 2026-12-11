package Java.JAVA_DSA;

/**
 * ============================================================================
 * FREQUENCY OF EVERY DIGIT IN A NUMBER: STRING NESTED LOOP VS. int[10] ARRAY
 * ============================================================================
 * 1. Approach 1 — String Conversion + Nested Loop with Duplicate Skip:
 *    Converts 'num' to a String via 'String.valueOf(num)'. For each index 'i',
 *    scans backward ('0' to 'i - 1') to skip digits already printed, then scans
 *    the entire String to count total occurrences of 'k'.
 *    - Time Complexity : O(D^2) where D = number of digits.
 *    - Auxiliary Space : O(D) for the String representation.
 * 2. Approach 2 — Digit Frequency Array 'int[10]' (Optimal Counterpart):
 *    Because base-10 digits only range from 0 to 9, an 'int[] freq = new int[10]'
 *    acts as a direct-address hash table. Extracting digits via '% 10' and '/ 10'
 *    counts every digit in a single pass.
 *    - Time Complexity : O(D) linear time.
 *    - Auxiliary Space : O(1) constant space (fixed 10-element int array).
 * ============================================================================
 */
// Find number of times each digit occurs
public class _007Q5_CountOccurrence {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. STRING CONVERSION + NESTED LOOP WITH DUPLICATE SKIP (O(D^2))
        // --------------------------------------------------------------------
        System.out.println("--- 1. String Nested Loop Frequency Output ---");
        // Define number
        int num = 1234556765;

        // Convert to string
        String Num = String.valueOf(num);

        // Find count
        for (int i = 0; i <= Num.length() - 1; i++) {
            char k = Num.charAt(i);

            // Remove duplicates:
            // already counted -> skip else keep
            // remove duplicates: check only BEFORE i
            boolean alreadyCounted = false;
            for (int x = 0; x < i; x++) {
                if (Num.charAt(x) == k) {
                    alreadyCounted = true;
                    break;
                }
            }
            if (alreadyCounted) continue;

            int count = 0;
            for (int j = 0; j <= Num.length() - 1; j++) {
                if (k == Num.charAt(j)) {
                    count++;
                }
            }
            System.out.println("Value of " + k + " is " + count);
        }

        // --------------------------------------------------------------------
        // 2. OPTIMAL O(D) FREQUENCY ARRAY APPROACH (COUNTERPART EXAMPLE)
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Optimal O(D) int[10] Frequency Array Output ---");
        countAllDigitsOptimal(num);
    }

    // ------------------------------------------------------------------------
    // A. OPTIMAL SINGLE-PASS FREQUENCY COUNTER USING int[10] (COUNTERPART)
    // ------------------------------------------------------------------------
    static void countAllDigitsOptimal(long num) {
        int[] freq = new int[10]; // Indices 0..9 store counts for digits '0'..'9'

        if (num == 0) {
            freq[0] = 1;
        } else {
            if (num < 0) {
                num = -num; // Normalize negative numbers so '-' isn't counted
            }
            while (num > 0) {
                int digit = (int) (num % 10);
                freq[digit]++;
                num /= 10;
            }
        }

        for (int d = 0; d < 10; d++) {
            if (freq[d] > 0) {
                System.out.println("Digit " + d + " occurs " + freq[d] + " time(s)");
            }
        }
    }
}

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Negative Numbers in String.valueOf(num):
 *    If 'num' is negative (e.g., -122), 'String.valueOf(-122)' includes '-' at
 *    index 0, so the String loop will print "Value of - is 1" unless you take
 *    'Math.abs(num)' first.
 *
 * 2. Why Checking 'x < i' Is Smart (Preserving First-Appearance Order):
 *    In your String loop, checking 'for (int x = 0; x < i; x++)' ensures every
 *    unique digit is printed once in the exact order it first appears (1, 2, 3,
 *    4, 5, 6, 7), whereas the 'int[10]' frequency array prints digits in sorted
 *    numerical order (0 -> 9). Both are valid depending on problem requirements!
 *
 * 3. 32-Bit Integer Range Limit:
 *    Your test value 1,234,556,765 fits within Integer.MAX_VALUE (2,147,483,647).
 *    For numbers with 11+ digits, use 'long' instead of 'int'.
 * ============================================================================
 */