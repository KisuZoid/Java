package Java.JAVA_DSA;

import java.util.Arrays;

/**
 * ============================================================================
 * MERGE SORT ALGORITHM (DIVIDE & CONQUER): COPY-BASED VS. IN-PLACE INDEXING
 * ============================================================================
 * 1. Divide & Conquer Strategy:
 *    - Divide  : Split the array into two halves at 'mid'.
 *    - Conquer : Recursively sort the left half and the right half until each
 *                subarray has 1 element (base case: trivially sorted).
 *    - Combine : Merge the two sorted halves into a single sorted array using
 *                three pointers (i for left, j for right, k for merged 'mix').
 * 2. Two Implementations in This File:
 *    - mergeSort(arr)              : Allocates new subarrays at every split via
 *                                    Arrays.copyOfRange() and returns a new sorted array.
 *    - mergeSortInPlace(arr, s, e) : Avoids copying subarrays during splitting by
 *                                    passing half-open index bounds [s, e) and
 *                                    writing 'mix' back into 'arr' via System.arraycopy().
 * 3. Stable Sorting Algorithm: Preserves relative order of duplicate elements
 *    (use '<=' when comparing left vs. right to keep equal elements in order).
 * 4. Time & Space Complexity:
 *    - Best, Average & Worst Case Time : O(N log N) — log2(N) recursion tree
 *                                        levels, with O(N) merging work per level.
 *    - Auxiliary Space                 : O(N) — for the temporary 'mix' array
 *                                        plus O(log N) recursion call stack.
 * ============================================================================
 */
public class _039_MergeSort {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. COPY-BASED MERGE SORT (RETURNS NEW SORTED ARRAY)
        // --------------------------------------------------------------------
        System.out.println("--- 1. Copy-Based Merge Sort Output ---");
        int[] arr = {5, 4, 3, 2, 1};
        System.out.println("Before sorting: " + Arrays.toString(arr));
        arr = mergeSort(arr);
        System.out.println("After sorting:  " + Arrays.toString(arr));

        // --------------------------------------------------------------------
        // 2. INDEX-BASED (IN-PLACE) MERGE SORT USING HALF-OPEN RANGE [s, e)
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Index-Based (In-Place) Merge Sort Output ---");
        int[] arr2 = {5, 4, 3, 2, 1};
        System.out.println("Before sorting: " + Arrays.toString(arr2));
        mergeSortInPlace(arr2, 0, arr2.length);
        System.out.println("After sorting:  " + Arrays.toString(arr2));
    }

    // ------------------------------------------------------------------------
    // A. INDEX-BASED MERGE SORT [s, e) WITHOUT SUBARRAY COPIES -> O(N log N)
    // ------------------------------------------------------------------------
    // Using index bounds [s, e) without making subarray copies
    static void mergeSortInPlace(int[] arr, int s, int e) {
        if (arr == null || e - s <= 1) {
            return;
        }

        int mid = s + (e - s) / 2; // Overflow-safe midpoint equivalent to (s + e) / 2

        mergeSortInPlace(arr, s, mid);
        mergeSortInPlace(arr, mid, e);

        mergeInPlace(arr, s, mid, e);
    }

    private static void mergeInPlace(int[] arr, int s, int m, int e) {
        int[] mix = new int[e - s]; // new int[size] -> allocates temporary array of size (e - s)

        // Pointers for all 3 arrays: left [s..m), right [m..e), and merged 'mix' [0..e-s)
        int i = s;
        int j = m;
        int k = 0;

        while (i < m && j < e) {
            if (arr[i] <= arr[j]) { // '<=' ensures equal elements from left stay before right (Stability)
                mix[k] = arr[i];
                i++;
            } else {
                mix[k] = arr[j];
                j++;
            }
            k++;
        }

        // If one of the halves still has remaining elements, copy them over
        while (i < m) {
            mix[k] = arr[i];
            i++;
            k++;
        }

        while (j < e) {
            mix[k] = arr[j];
            j++;
            k++;
        }

        // Manual loop alternative (Preserved):
        // for (int l = 0; l < mix.length; l++) {
        //     arr[s + l] = mix[l];
        // }
        // or
        System.arraycopy(mix, 0, arr, s + 0, mix.length);
    }

    // ------------------------------------------------------------------------
    // B. COPY-BASED MERGE SORT USING Arrays.copyOfRange() -> O(N log N)
    // ------------------------------------------------------------------------
    // Using recursion with new subarray copies at each split
    static int[] mergeSort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return arr;
        }

        int mid = arr.length / 2;

        // copyOfRange: Copies the specified range [from, to) of the specified array into a new array
        int[] left = mergeSort(Arrays.copyOfRange(arr, 0, mid));
        int[] right = mergeSort(Arrays.copyOfRange(arr, mid, arr.length));

        return merge(left, right);
    }

    private static int[] merge(int[] first, int[] second) {
        int[] mix = new int[first.length + second.length]; // new int[size] -> allocates merged array

        // Pointers for all 3 arrays
        int i = 0;
        int j = 0;
        int k = 0;

        while (i < first.length && j < second.length) {
            if (first[i] <= second[j]) {
                mix[k] = first[i];
                i++;
            } else {
                mix[k] = second[j];
                j++;
            }
            k++;
        }

        // If one of the arrays is not complete, copy the remaining elements
        while (i < first.length) {
            mix[k] = first[i];
            i++;
            k++;
        }

        while (j < second.length) {
            mix[k] = second[j];
            j++;
            k++;
        }

        return mix;
    }
}

/*
 * ============================================================================
 * PERSONAL MERGE SORT LOGIC, DRY RUN & COMPLEXITY NOTES (PRESERVED):
 * ============================================================================
 * Logic:
 *     1. Divide array into two parts.
 *     2. Get both parts sorted via recursion.
 *     3. Merge the sorted parts.
 *
 * Example merge trace:
 *     arr1 = {3, 5, 9, 19, 20}
 *     arr2 = {4, 6, 8}
 *
 *     newArray = {3, 4, 5, 6, 8, 9, 19, 20} <- merge arr1 and arr2 by comparing
 *     the current front elements from both arrays.
 *
 * Complexity:
 *     - At every level, N elements are being merged together -> O(N) per level.
 *     - Total levels in the recursion tree = log2(N).
 *     - Time complexity : O(N * log(N)) across Best, Average, and Worst cases.
 *     - Space complexity: O(N) auxiliary space.
 * ============================================================================
 */

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Half-Open [s, e) Convention in mergeSortInPlace(arr, 0, arr.length):
 *    Notice that 'e' is EXCLUSIVE ('arr.length', NOT 'arr.length - 1')!
 *    - Base case is 'e - s <= 1' (1 element remaining).
 *    - Left recursive call is '[s, mid)' and right recursive call is '[mid, e)'
 *      (NOT 'mid + 1', because 'mid' was excluded from the left half!).
 *    Mixing inclusive 'arr.length - 1' with this half-open logic will drop the
 *    last element of the array!
 *
 * 2. Empty Array Guard ('<= 1' vs. '== 1'):
 *    In your original base cases ('if (arr.length == 1)' and 'if (e - s == 1)'),
 *    passing an empty array ({}) skips the base case ('0 == 1' is false) and
 *    calls 'mergeSort(new int[0])' infinitely until StackOverflowError! Using
 *    '<= 1' safely handles both 0-element and 1-element arrays.
 *
 * 3. Use '<=' (Not Strict '<') During Merge to Keep Merge Sort Stable:
 *    Comparing 'if (arr[i] <= arr[j])' ensures that when two elements are equal,
 *    the element from the left half is always placed first—preserving Merge
 *    Sort's stability.
 * ============================================================================
 */