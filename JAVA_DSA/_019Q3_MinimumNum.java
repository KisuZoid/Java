package Java.JAVA_DSA;

import java.util.Arrays;

/**
 * ============================================================================
 * FINDING MINIMUM & MAXIMUM ELEMENT IN AN ARRAY (LINEAR SCAN)
 * ============================================================================
 * 1. Linear Scan Approach: Assume the first element 'arr[0]' is the initial
 *    minimum (or maximum), then traverse every element in the array once and
 *    update 'value' whenever a smaller (or larger) element is found.
 * 2. Why Start at arr[0]: Starting with 'arr[0]' guarantees the algorithm works
 *    correctly even if all elements in the array are negative (unlike starting
 *    at 0).
 * 3. Single-Pass Min & Max (Counterpart): Both minimum and maximum can be
 *    tracked simultaneously in one loop, returning 'new int[]{min, max}'.
 * 4. Time & Space Complexity: O(N) time (every element must be inspected at
 *    least once in an unsorted array) and O(1) auxiliary space.
 * ============================================================================
 */
public class _019Q3_MinimumNum {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. FINDING MAXIMUM & MINIMUM IN AN UNSORTED ARRAY
        // --------------------------------------------------------------------
        System.out.println("--- 1. Max & Min Element Output ---");
        int[] nums = {18, 29, 46, 28, 11, 59, 75, 180, 12, 03, 13};
        System.out.println("Maximum element: " + max(nums));
        System.out.println("Minimum element: " + min(nums));

        // --------------------------------------------------------------------
        // 2. SINGLE-PASS MIN & MAX TOGETHER (COUNTERPART EXAMPLE)
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Single-Pass {min, max} Output ---");
        System.out.println("{min, max}: " + Arrays.toString(minAndMax(nums)));
    }

    // ------------------------------------------------------------------------
    // A. FIND MAXIMUM ELEMENT IN ARRAY
    // ------------------------------------------------------------------------
    static int max(int[] arr) {
        if (arr == null || arr.length == 0) {
            return Integer.MIN_VALUE;
        }

        int value = arr[0];
        for (int element : arr) {
            if (value < element) {
                value = element;
            }
        }
        return value;
    }

    // ------------------------------------------------------------------------
    // B. FIND MINIMUM ELEMENT IN ARRAY
    // ------------------------------------------------------------------------
    static int min(int[] arr) {
        if (arr == null || arr.length == 0) {
            return Integer.MAX_VALUE;
        }

        int value = arr[0];
        for (int element : arr) {
            if (value > element) {
                value = element;
            }
        }
        return value;
    }

    // ------------------------------------------------------------------------
    // C. FIND BOTH MIN AND MAX IN A SINGLE PASS (COUNTERPART EXAMPLE)
    // ------------------------------------------------------------------------
    static int[] minAndMax(int[] arr) {
        if (arr == null || arr.length == 0) {
            return new int[]{-1, -1};
        }

        int minVal = arr[0];
        int maxVal = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < minVal) {
                minVal = arr[i];
            } else if (arr[i] > maxVal) {
                maxVal = arr[i];
            }
        }
        return new int[]{minVal, maxVal};
    }
}

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Leading Zero = Octal (Base-8) Literal Trap ('03' in your array):
 *    In Java, any integer literal starting with a leading '0' (like '03' in
 *    your array) is parsed as an OCTAL (base-8) number!
 *      - '03' works here because 3 in octal equals 3 in decimal.
 *      - However, writing '08' or '09' causes a compilation error ("integer
 *        number too large"), and '012' evaluates to 10 in decimal (not 12)!
 *    Avoid leading zeros on decimal integers.
 *
 * 2. Empty Array Guard Before Accessing arr[0]:
 *    If 'arr' is empty (new int[0]), 'int value = arr[0];' immediately throws
 *    ArrayIndexOutOfBoundsException: Index 0 out of bounds for length 0. Always
 *    check 'if (arr == null || arr.length == 0)' before reading 'arr[0]'.
 *
 * 3. Returning Index of Min/Max vs. Value of Min/Max:
 *    When a DSA problem asks for the POSITION of the minimum element rather than
 *    its value, track 'int minIndex = 0;' with a standard index loop instead of
 *    an enhanced for-each loop.
 * ============================================================================
 */