package Java.JAVA_DSA;

/**
 * ============================================================================
 * SEARCH IN ROTATED SORTED ARRAY (LEETCODE 33): RECURSIVE & ITERATIVE BS
 * ============================================================================
 * 1. Core Property of a Rotated Sorted Array:
 *    Even though the array is rotated around a pivot (e.g., {5, 6, 7, 8, 9, 1, 2, 3}),
 *    splitting at 'mid' ALWAYS guarantees that AT LEAST ONE HALF (either left
 *    [s .. mid] or right [mid .. e]) is strictly sorted!
 * 2. Recursive Decision Tree:
 *    - Base Case 1: 's > e' -> target is not in array -> return -1.
 *    - Base Case 2: 'arr[m] == target' -> target found -> return 'm'.
 *    - Case A (Left Half Sorted: 'arr[s] <= arr[m]'):
 *        If 'target' lies inside '[arr[s], arr[m]]', recurse left '[s, m - 1]';
 *        otherwise, recurse right '[m + 1, e]'.
 *    - Case B (Right Half Sorted: 'arr[s] > arr[m]'):
 *        If 'target' lies inside '[arr[m], arr[e]]', recurse right '[m + 1, e]';
 *        otherwise, recurse left '[s, m - 1]'.
 * 3. Time & Space Complexity:
 *    - Recursive : O(log N) time, O(log N) recursion call stack space.
 *    - Iterative (Counterpart): O(log N) time, O(1) auxiliary space.
 * ============================================================================
 */
public class _038_Q2_rotatedBS_Recurssion {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. RECURSIVE SEARCH IN ROTATED SORTED ARRAY (YOUR APPROACH)
        // --------------------------------------------------------------------
        System.out.println("--- 1. Recursive Rotated Binary Search Output ---");
        int[] arr = {5, 6, 7, 8, 9, 1, 2, 3}; // Rotated Binary Search: s = 0 (val 5), length = 8 => mid = 3 (val 8), e = 7 (val 3)
        System.out.println("Search for 10 (absent): " + search(arr, 10, 0, arr.length - 1));
        System.out.println("Search for 7 (left):    " + search(arr, 7, 0, arr.length - 1));
        System.out.println("Search for 2 (right):   " + search(arr, 2, 0, arr.length - 1));

        /*
        Personal Dry-Run Notes (Preserved):
        Let's search for 7, i.e., target = 7:

            if arr[s] <= arr[mid] --> i.e., we know that LHS part from mid is a sorted array
                if key >= arr[s] && key <= arr[mid]
                    end = mid - 1
                else
                    s = m + 1

            if key >= arr[m] && key <= arr[e]
                s = m + 1
            else
                e = m - 1
        */

        // --------------------------------------------------------------------
        // 2. ITERATIVE O(1) SPACE ROTATED BINARY SEARCH (COUNTERPART EXAMPLE)
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Iterative O(1) Space Rotated Binary Search Output ---");
        System.out.println("Iterative search for 2: " + searchIterative(arr, 2));
        System.out.println("Iterative search for 5: " + searchIterative(arr, 5));
    }

    // ------------------------------------------------------------------------
    // A. RECURSIVE ROTATED BINARY SEARCH -> O(log N) TIME, O(log N) SPACE
    // ------------------------------------------------------------------------
    static int search(int[] arr, int target, int s, int e) {
        if (s > e) {
            return -1;
        }

        int m = s + (e - s) / 2;
        if (arr[m] == target) {
            return m;
        }

        // Case 1: Left half [s .. m] is sorted
        if (arr[s] <= arr[m]) {
            if (target >= arr[s] && target <= arr[m]) {
                return search(arr, target, s, m - 1);
            } else {
                return search(arr, target, m + 1, e);
            }
        }

        // Case 2: Otherwise, right half [m .. e] MUST be sorted
        if (target >= arr[m] && target <= arr[e]) {
            return search(arr, target, m + 1, e);
        }
        return search(arr, target, s, m - 1);
    }

    // ------------------------------------------------------------------------
    // B. COUNTERPART APPROACH: ITERATIVE ROTATED BINARY SEARCH -> O(1) SPACE
    // ------------------------------------------------------------------------
    static int searchIterative(int[] arr, int target) {
        if (arr == null || arr.length == 0) {
            return -1;
        }

        int s = 0;
        int e = arr.length - 1;

        while (s <= e) {
            int m = s + (e - s) / 2;
            if (arr[m] == target) {
                return m;
            }

            if (arr[s] <= arr[m]) {
                if (target >= arr[s] && target <= arr[m]) {
                    e = m - 1;
                } else {
                    s = m + 1;
                }
            } else {
                if (target >= arr[m] && target <= arr[e]) {
                    s = m + 1;
                } else {
                    e = m - 1;
                }
            }
        }
        return -1;
    }
}

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Why 'arr[s] <= arr[m]' MUST Use '<=' Instead of Strict '<':
 *    When the search window narrows down to 2 elements (e.g., [3, 1] with
 *    s = 0, e = 1), integer division gives 'm = 0 + (1 - 0) / 2 = 0', so
 *    's == m'! With strict '<' ('arr[s] < arr[m]'), '3 < 3' is FALSE and it
 *    would wrongly treat [3] as unsorted and discard '1' on the right! Using
 *    '<=' handles the 2-element base case cleanly.
 *
 * 2. Duplicate Elements Edge Case (LeetCode 81: Search in Rotated Sorted Array II):
 *    If the array contains duplicates (e.g., {2, 5, 6, 0, 0, 1, 2} or {1, 0, 1, 1, 1}),
 *    'arr[s] == arr[m] == arr[e]' makes it impossible to tell which half is
 *    sorted—in that variant, shrink both ends ('s++' and 'e--') when
 *    'arr[s] == arr[m] && arr[m] == arr[e]', which degrades worst-case time to O(N).
 *
 * 3. Always Return Recursive Calls:
 *    Every recursive branch must use 'return search(...)' so the found index
 *    bubbles back up through all active Stack frames to main().
 * ============================================================================
 */