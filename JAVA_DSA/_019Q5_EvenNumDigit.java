package Java.JAVA_DSA;

import java.util.ArrayList;

/**
 * ============================================================================
 * FIND NUMBERS WITH EVEN NUMBER OF DIGITS (LEETCODE 1295) — MULTIPLE APPROACHES
 * ============================================================================
 * 1. Problem Statement: Given an array 'nums' of integers, return how many of
 *    them contain an even number of digits (e.g., 12 -> 2 digits, 7896 -> 4 digits).
 * 2. Approach 1 — String Conversion (Integer.toString / String.valueOf):
 *    Converts each integer to a String and checks 'length() % 2 == 0'.
 *    - Storing matches in an ArrayList uses O(N) auxiliary space.
 *    - Incrementing an 'int count' directly reduces auxiliary space to O(1).
 * 3. Approach 2 — Repeated Division by 10 (digit / findNum):
 *    Counts digits mathematically by dividing 'val = val / 10' until 0, taking
 *    O(D) time per number (where D = number of digits) and O(1) space.
 * 4. Approach 3 — Logarithmic Formula (Math.log10 — Counterpart):
 *    Computes '(int) Math.log10(num) + 1' in O(1) time per number.
 * ============================================================================
 */
public class _019Q5_EvenNumDigit {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. STRING CONVERSION APPROACHES (ARRAYLIST VS. DIRECT COUNTER)
        // --------------------------------------------------------------------
        System.out.println("--- 1. String Conversion Approaches Output ---");
        int[] nums = {12, 345, 2, 6, 7896};
        System.out.println("EvenDigit (Integer.toString + ArrayList): " + EvenDigit(nums));
        System.out.println("EvenDig (String.valueOf + O(1) count):    " + EvenDig(nums));
        System.out.println("EvenDigitEnhance (for-each + ArrayList):  " + EvenDigitEnhance(nums));

        // --------------------------------------------------------------------
        // 2. MATHEMATICAL DIVISION & LOG10 APPROACHES (COUNTERPART CALLS)
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Division & Log10 Approaches Output ---");
        System.out.println("findNum (repeated / 10 division):         " + findNum(nums));
        System.out.println("findNumLog10 (O(1) Math.log10 shortcut):  " + findNumLog10(nums));
    }

    // ------------------------------------------------------------------------
    // A. CONVERT INTO STRING VIA WRAPPER 'Integer' & COLLECT IN ARRAYLIST
    // ------------------------------------------------------------------------
    // Convert into string, take length
    static int EvenDigit(int[] arr) {
        ArrayList<Integer> result = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            Integer element = arr[i];

            if (element.toString().length() % 2 == 0) {
                result.add(element);
            }
        }
        return result.size();
    }

    // ------------------------------------------------------------------------
    // B. ENHANCED FOR-LOOP USING String.valueOf() + ARRAYLIST
    // ------------------------------------------------------------------------
    // Enhanced for loop
    static int EvenDigitEnhance(int[] arr) {
        ArrayList<Integer> result = new ArrayList<>();
        for (int element : arr) {
            // if (element.toString().length() % 2 == 0) { --> for this, Integer element is required
            //     result.add(element);
            // }

            // or

            if (String.valueOf(element).length() % 2 == 0) {
                result.add(element);
            }
        }
        return result.size();
    }

    // ------------------------------------------------------------------------
    // C. OPTIMIZED STRING APPROACH: O(1) SPACE COUNTER (NO ARRAYLIST NEEDED)
    // ------------------------------------------------------------------------
    static int EvenDig(int[] arr) {
        int count = 0;
        for (int element : arr) {
            if (String.valueOf(element).length() % 2 == 0) {
                count++;
            }
        }
        return count;
    }

    // ------------------------------------------------------------------------
    // D. MATHEMATICAL APPROACH: COUNT DIGITS VIA DIVISION BY 10
    // ------------------------------------------------------------------------
    // Count digits in a number
    static int findNum(int[] arr) {
        int count = 0;

        for (int element : arr) {
            if (CheckEven(element)) {
                count++;
            }
        }
        return count;
    }

    static int digit(int val) {
        if (val < 0) {
            val = val * -1; // Normalize negative numbers so while(val > 0) works
        }
        if (val == 0) {
            return 1; // 0 has 1 digit (without this check, while(val > 0) returns 0!)
        }

        int count = 0;
        while (val > 0) {
            count++;
            val = val / 10;
        }
        return count;
    }

    static boolean CheckEven(int num) {
        int numberOfDigits = digit(num);
        // if (numberOfDigits % 2 == 0) {
        //     return true;
        // }
        // return false;

        // or

        return numberOfDigits % 2 == 0;
    }

    // ------------------------------------------------------------------------
    // E. O(1) LOGARITHMIC DIGIT COUNT SHORTCUT (COUNTERPART EXAMPLE)
    // ------------------------------------------------------------------------
    static int digitLog10(int val) {
        if (val < 0) {
            val = val * -1;
        }
        if (val == 0) {
            return 1;
        }
        return (int) (Math.log10(val)) + 1;
    }

    static int findNumLog10(int[] arr) {
        int count = 0;
        for (int element : arr) {
            if (digitLog10(element) % 2 == 0) {
                count++;
            }
        }
        return count;
    }
}

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Zero (0) Edge Case in 'while (val > 0)':
 *    In your original 'digit(int val)' loop, passing 'val = 0' skips the
 *    'while (val > 0)' loop completely and returns 0 digits (and 0 % 2 == 0
 *    would falsely treat 0 as having an even number of digits!). Always handle
 *    'if (val == 0) return 1;' explicitly.
 *
 * 2. Negative Numbers Break Both String.valueOf() and while(val > 0):
 *    - 'String.valueOf(-12).length()' returns 3 because it counts the '-' sign!
 *    - 'while (val > 0)' returns 0 for any negative number unless you convert
 *      'val = val * -1' (or use Math.abs) first.
 *
 * 3. Math.log10(0) Returns -Infinity:
 *    If using the fast '(int) Math.log10(val) + 1' formula, passing 0 or a
 *    negative number yields -Infinity or NaN, so always guard 'val <= 0' first.
 * ============================================================================
 */