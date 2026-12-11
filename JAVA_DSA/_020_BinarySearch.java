package Java.JAVA_DSA;

/**
 * ============================================================================
 * BINARY SEARCH ALGORITHM (ASCENDING & DESCENDING SORTED ARRAYS)
 * ============================================================================
 * 1. Prerequisite: Binary Search works ONLY on a sorted (monotonic) array—
 *    either ascending or descending.
 * 2. Divide & Conquer (Halving Search Space): Compares target with the middle
 *    element 'arr[midIndex]' and eliminates half of the remaining search space
 *    on every iteration until 'start > end'.
 * 3. Overflow-Safe Midpoint Formula: Always compute 'start + (end - start) / 2'
 *    instead of '(start + end) / 2' to prevent signed 32-bit integer overflow
 *    when 'start + end > Integer.MAX_VALUE'.
 * 4. Time & Space Complexity:
 *    - Best Case Time : O(1) — target is the very first middle element checked.
 *    - Worst Case Time: O(log N) — search space halves at each step (N -> N/2 -> ... -> 1).
 *    - Auxiliary Space: O(1) iterative (O(log N) call stack if written recursively).
 * ============================================================================
 */
public class _020_BinarySearch {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. BINARY SEARCH ON ASCENDING SORTED ARRAY
        // --------------------------------------------------------------------
        System.out.println("--- 1. Ascending Binary Search Output ---");
        int[] arr = {-18, -1, 0, 2, 3, 4, 6, 7, 8, 9, 25, 45, 67, 68, 78, 89, 99};
        int BS = binarySearch(arr, -1);
        System.out.println("Index of -1 in ascending array: " + BS);

        // --------------------------------------------------------------------
        // 2. BINARY SEARCH ON DESCENDING SORTED ARRAY (COUNTERPART EXAMPLE)
        // --------------------------------------------------------------------
        // Implements the descending array case noted in your study comments below.
        System.out.println("\n--- 2. Descending Binary Search Output ---");
        int[] descArr = {90, 80, 70, 60, 50, 40, 30, 20, 10, 5, 1, 0};
        System.out.println("Index of 20 in descending array: " + binarySearchDescending(descArr, 20));
    }

    // ------------------------------------------------------------------------
    // A. ASCENDING BINARY SEARCH (RETURN INDEX, OR -1 IF NOT FOUND)
    // ------------------------------------------------------------------------
    // Return index
    // Return -1 if it does not exist
    static int binarySearch(int[] arr, int target) {
        if (arr == null || arr.length == 0) {
            return -1;
        }

        int start, end, midIndex;
        start = 0;
        end = arr.length - 1;

        while (start <= end) {
            // Find the middle element
            // midIndex = (start + end) / 2; --> might be possible that start + end exceeds the range of int in Java

            midIndex = start + (end - start) / 2; // Better approach, algebraically same as (start + end) / 2

            if (target < arr[midIndex]) {
                end = midIndex - 1;
            } else if (target > arr[midIndex]) {
                start = midIndex + 1;
            } else {
                // Answer found
                return midIndex;
            }
        }
        return -1;

        // My initial draft code (Preserved):
        // midIndex = (start + end) / 2;
        // middle = arr[midIndex];
        //
        // while (target != middle) {
        //     if (arr[start] > arr[end]) {
        //         return -1;
        //     }
        //
        //     midIndex = (start + end) / 2;
        //     middle = arr[midIndex];
        //
        //     if (target < middle) {
        //         end = midIndex - 1;
        //     } else if (target > middle) {
        //         start = midIndex + 1;
        //     }
        // }
        // return midIndex;
    }

    // ------------------------------------------------------------------------
    // B. DESCENDING BINARY SEARCH (COUNTERPART EXAMPLE)
    // ------------------------------------------------------------------------
    static int binarySearchDescending(int[] arr, int target) {
        if (arr == null || arr.length == 0) {
            return -1;
        }

        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {
            int midIndex = start + (end - start) / 2;

            if (target > arr[midIndex]) {
                end = midIndex - 1;   // Larger elements lie to the left
            } else if (target < arr[midIndex]) {
                start = midIndex + 1; // Smaller elements lie to the right
            } else {
                return midIndex;      // Answer found
            }
        }
        return -1;
    }
}

/*
 * ============================================================================
 * PERSONAL BINARY SEARCH ALGORITHM, DRY RUN & COMPLEXITY NOTES (PRESERVED):
 * ============================================================================
 * For sorted array:
 *     arr = {2, 4, 5, 6, 8, 10, 45, 65, 84, 99} --> ascending sorted
 *     target = 65
 *
 * Algo:
 *     total indices: 9 (0 to 9)
 *
 *     1. Find the middle element --> let x (and array is sorted in ascending order).
 *     2. If mid element (x) < target --> search right (new start = mid + 1th element),
 *        else search left (new end = mid - 1th element), as left side of x elements
 *        are smaller than x, and vice-versa right side elements are greater than x.
 *     3. Repeat until middle element == target element --> answer.
 *     4. If start > end : element not found.
 *
 * Dry run:
 *     total indices = 9 (0-9) => half (0 + 9) / 2 => 4.5 i.e. 4
 *     4th element --> 8 < target (65) => search right
 *
 *     Now we check: {10, 45, 65, 84, 99} --> new start = 5 (value 10)
 *     Indices from 5-9 => half (5 + 9) / 2 => 7
 *     7th element --> 65 == target => answer.
 *
 * For descending array: arr = {90, 80, 70, 60, 50, 40, 30, 20, 10, 5, 1, 0}
 *     target > middle => search left and end = mid - 1
 *     target < middle => search right and start = mid + 1
 *
 * Time Complexity:
 *     Best case : O(1)
 *     Worst case: O(log N)
 * ============================================================================
 */

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Why 'while (start <= end)' Must Use '<=' Instead of '<':
 *    When 'start == end', there is still ONE remaining candidate element at
 *    that index. Using 'while (start < end)' exits one step early and misses
 *    the target whenever it sits at the final narrowed index.
 *
 * 2. Why Your Initial Draft Loop Had Edge-Case Issues:
 *    In your commented draft ('while (target != middle)'):
 *      - If 'target' is smaller than arr[0] or larger than arr[length - 1],
 *        'end' can become -1 or 'start' can become arr.length BEFORE 'arr[start] > arr[end]'
 *        is checked, throwing ArrayIndexOutOfBoundsException!
 *      - Always prefer 'while (start <= end)' as you did in your final version.
 *
 * 3. Unsorted Input Produces Silent Wrong Answers:
 *    Binary Search does NOT throw an error on an unsorted array—it simply
 *    discards the wrong half and returns -1 even if the target exists.
 * ============================================================================
 */