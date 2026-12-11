package Java.JAVA_DSA;

/**
 * ============================================================================
 * ORDER-AGNOSTIC BINARY SEARCH (UNKNOWN ASCENDING OR DESCENDING ORDER)
 * ============================================================================
 * 1. Problem Context: Used when an array is guaranteed to be sorted, but we do
 *    NOT know beforehand whether it is sorted in ascending or descending order.
 * 2. Determining Sort Direction via Extremes: Compare the first element
 *    'arr[start]' with the last element 'arr[end]' (`boolean isAsc = arr[start] < arr[end]`).
 *    Checking the extremes avoids false ties when adjacent elements are duplicates
 *    (e.g., {3, 3, 3, 4, 5, 6, 7}).
 * 3. Unified Search Loop:
 *    - First check if 'target == arr[midIndex]' (identical for both orders).
 *    - If 'isAsc' is true : go left when 'target < arr[midIndex]', else right.
 *    - If 'isAsc' is false: go left when 'target > arr[midIndex]', else right.
 * 4. Time & Space Complexity: O(log N) worst-case time, O(1) best-case time,
 *    and O(1) auxiliary space.
 * ============================================================================
 */
// We don't know if the array is sorted in ascending or descending order
public class _021_OrderAgnosticBS {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. TESTING ASCENDING AND DESCENDING ARRAYS
        // --------------------------------------------------------------------
        System.out.println("--- 1. Order-Agnostic Binary Search Output ---");
        int[] arrAsc = {-18, -1, 0, 2, 3, 4, 6, 7, 8, 9, 25, 45, 67, 68, 78, 89, 99};
        int[] arrDes = {90, 80, 70, 60, 50, 40, 30, 20, 10, 5, 1, 0, -1, -2, -18, -27};

        System.out.println("Target 0 in ascending array (index):  " + orderAgnosticBS(arrAsc, 0));
        System.out.println("Target 10 in descending array (index): " + orderAgnosticBS(arrDes, 10));

        // --------------------------------------------------------------------
        // 2. EDGE CASE: ALL DUPLICATE ELEMENTS / SINGLE ELEMENT (COUNTERPART)
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Edge Case (All Equal / Single Element) Output ---");
        int[] allEqual = {3, 3, 3, 3, 3};
        System.out.println("Target 3 in all-equal array (index):   " + orderAgnosticBS(allEqual, 3));
        System.out.println("Target 9 in all-equal array (index):   " + orderAgnosticBS(allEqual, 9));
    }

    // ------------------------------------------------------------------------
    // A. ORDER-AGNOSTIC BINARY SEARCH IMPLEMENTATION
    // ------------------------------------------------------------------------
    static int orderAgnosticBS(int[] arr, int target) {
        if (arr == null || arr.length == 0) {
            return -1;
        }

        int start = 0;
        int end = arr.length - 1;

        // Find whether the array is sorted in ascending or descending order
        boolean isAsc = arr[start] < arr[end];

        while (start <= end) {
            int midIndex = start + (end - start) / 2;

            if (target == arr[midIndex]) {
                return midIndex;
            }

            if (isAsc) {
                if (target < arr[midIndex]) {
                    end = midIndex - 1;
                } else {
                    start = midIndex + 1;
                }
            } else {
                if (target > arr[midIndex]) {
                    end = midIndex - 1;
                } else {
                    start = midIndex + 1;
                }
            }
        }
        return -1;
    }
}

/*
 * ============================================================================
 * PERSONAL ORDER-AGNOSTIC BINARY SEARCH NOTES (PRESERVED):
 * ============================================================================
 * - If arr[start] < arr[end] => increasing (ascending) order sorted
 * - If arr[start] > arr[end] => decreasing (descending) order sorted
 *   [Note: Originally written with '>' and '<' swapped in the comment below,
 *    while your code 'boolean isAsc = arr[start] < arr[end];' was completely right!]
 *
 * - Why check extremes (arr[start] and arr[end]) instead of adjacent elements:
 *   If we check any two adjacent elements, there might be a case where they
 *   are equal—like arr = [3, 3, 3, 4, 5, 6, 7]—where checking the first 2
 *   elements gives equal values. Hence, always check the extremes!
 * ============================================================================
 */

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Typo in Bottom Comment (< vs. >):
 *    Your Java code 'boolean isAsc = arr[start] < arr[end];' is 100% accurate,
 *    whereas your bottom comment accidentally flipped the signs ('if start > end =>
 *    increasing'). Remember: smaller at start and larger at end (<) = ascending!
 *
 * 2. When arr[start] == arr[end] (Single Element or All Duplicates):
 *    If 'arr = {3, 3, 3, 3, 3}' or 'arr = {5}', 'isAsc' evaluates to 'false'
 *    (descending branch), which still safely checks 'target == arr[midIndex]'
 *    and narrows down to return a valid index if found, or -1 if absent.
 *
 * 3. Empty or Null Array Guard:
 *    Accessing 'arr[end]' (`arr[arr.length - 1]`) on an empty array ({})
 *    throws ArrayIndexOutOfBoundsException at index -1 unless guarded by
 *    'if (arr == null || arr.length == 0) return -1;'.
 * ============================================================================
 */