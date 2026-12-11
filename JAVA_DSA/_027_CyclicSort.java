package Java.JAVA_DSA;

import java.util.Arrays;

/**
 * ============================================================================
 * CYCLIC SORT ALGORITHM (O(N) IN-PLACE SORTING FOR RANGE [1..N] OR [0..N-1])
 * ============================================================================
 * 1. Golden Interview Pattern (VVI):
 *    Whenever a problem gives an array of numbers in a continuous range [1 .. N]
 *    (or [0 .. N - 1]), ALWAYS think of Cyclic Sort first!
 * 2. Core Index Mapping Formula:
 *    - Range [1 .. N]     : Every value 'v' belongs at 'correct = v - 1'.
 *    - Range [0 .. N - 1] : Every value 'v' belongs at 'correct = v'.
 * 3. How It Works:
 *    Stay at index 'i' and keep swapping 'arr[i]' with 'arr[correct]' until
 *    the element sitting at 'i' is the right one ('arr[i] == arr[correct]').
 *    Only then advance 'i++'.
 * 4. Time & Space Complexity:
 *    - Best & Worst Case Time : O(N) linear time! In the worst case, each swap
 *      places at least one element into its permanent home (at most N - 1 swaps
 *      plus N comparisons = 2N - 1 operations -> O(N)).
 *    - Auxiliary Space        : O(1) — sorts strictly in-place.
 * ============================================================================
 */
public class _027_CyclicSort {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. CYCLIC SORT FOR RANGE [1 .. N] (YOUR APPROACH: index = value - 1)
        // --------------------------------------------------------------------
        System.out.println("--- 1. Cyclic Sort [1 .. N] Output ---");
        int[] arr = {3, 4, 5, 1, 2};
        System.out.println("Before sorting: " + Arrays.toString(arr));
        cyclicSort(arr);
        System.out.println("After sorting:  " + Arrays.toString(arr));

        // --------------------------------------------------------------------
        // 2. CYCLIC SORT FOR RANGE [0 .. N - 1] (COUNTERPART EXAMPLE)
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Cyclic Sort [0 .. N - 1] Output ---");
        int[] zeroBasedArr = {3, 0, 4, 1, 2};
        cyclicSortZeroToN(zeroBasedArr);
        System.out.println("After sorting:  " + Arrays.toString(zeroBasedArr));
    }

    // ------------------------------------------------------------------------
    // A. CYCLIC SORT FOR NUMBERS IN RANGE [1 .. N] -> O(N) TIME, O(1) SPACE
    // ------------------------------------------------------------------------
    static void cyclicSort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }

        int i = 0;
        while (i < arr.length) {
            int correct = arr[i] - 1;
            if (arr[i] != arr[correct]) {
                swap(arr, i, correct);
            } else {
                i++;
            }
        }
    }

    // ------------------------------------------------------------------------
    // B. HELPER: SWAP TWO ELEMENTS IN-PLACE BY INDEX
    // ------------------------------------------------------------------------
    static void swap(int[] arr, int first, int second) {
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
    }

    // ------------------------------------------------------------------------
    // C. COUNTERPART APPROACH: CYCLIC SORT FOR RANGE [0 .. N - 1]
    // ------------------------------------------------------------------------
    // Used in problems like Missing Number (LeetCode 268) where values start at 0.
    static void cyclicSortZeroToN(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }

        int i = 0;
        while (i < arr.length) {
            int correct = arr[i]; // Value 0 goes to index 0, value 1 to index 1, etc.
            if (arr[i] != arr[correct]) {
                swap(arr, i, correct);
            } else {
                i++;
            }
        }
    }
}

/*
 * ============================================================================
 * PERSONAL CYCLIC SORT INTERVIEW NOTES (PRESERVED):
 * ============================================================================
 * Interview:
 * When given numbers from range 1 to N => *Use cyclic sort* (VVI)
 *
 * "index = value - 1"
 * Direct swap elements into their target index.
 * ============================================================================
 */

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. NEVER Increment 'i++' Unconditionally (Use 'while', NOT 'for'):
 *    After swapping 'arr[i]' with 'arr[correct]', the NEW element that just
 *    landed at index 'i' may STILL not belong at index 'i'! You must re-check
 *    index 'i' until 'arr[i] == arr[correct]' before moving 'i++'.
 *
 * 2. Why Comparing 'arr[i] != arr[correct]' Is Better Than 'i != correct':
 *    When an array contains DUPLICATE numbers (e.g., Find the Duplicate Number,
 *    LeetCode 287), 'i' might not equal 'correct', yet 'arr[correct]' ALREADY
 *    holds the matching duplicate value! Comparing 'arr[i] != arr[correct]'
 *    naturally skips duplicates without getting stuck in an infinite swap loop.
 *
 * 3. Out-of-Range Values Guard (Missing Number / First Missing Positive):
 *    If an array of length N contains N itself (in 0-based [0..N]) or negative/
 *    out-of-bounds numbers (in LeetCode 41), 'correct' can be < 0 or >= arr.length.
 *    In those problems, always guard with:
 *        if (arr[i] > 0 && arr[i] <= arr.length && arr[i] != arr[correct])
 *    before calling swap() so you don't trigger ArrayIndexOutOfBoundsException.
 * ============================================================================
 */