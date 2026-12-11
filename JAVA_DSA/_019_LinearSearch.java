package Java.JAVA_DSA;

/**
 * ============================================================================
 * LINEAR SEARCH ALGORITHM: INDEX, ELEMENT & BOOLEAN VARIANTS
 * ============================================================================
 * 1. Linear Search: Sequentially inspects each element in an array one by one
 *    from index 0 to (length - 1) until the target is found or the end is reached.
 * 2. Works on Unsorted Data: Unlike Binary Search, Linear Search does NOT
 *    require the input array to be sorted.
 * 3. Return Variants:
 *    - Index-based (linearSearch): Returns index [0..N-1], or -1 if not found.
 *    - Value-based (LS / LS_Boxed): Returns the element itself, or a sentinel
 *      (Integer.MAX_VALUE / null) to avoid ambiguity when -1 is a valid element.
 *    - Boolean-based (LS_Bool): Returns true if present, false otherwise.
 * 4. Time & Space Complexity:
 *    - Best Case Time : O(1) — target is found at index 0 (1 comparison).
 *    - Worst Case Time: O(N) — target is at the last index or not present at all.
 *    - Auxiliary Space: O(1) — uses constant extra memory regardless of N.
 * ============================================================================
 */
public class _019_LinearSearch {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. LINEAR SEARCH RETURNING INDEX (WITH EMPTY/NOT-FOUND HANDLING)
        // --------------------------------------------------------------------
        System.out.println("--- 1. Linear Search (Return Index) Output ---");
        int[] nums = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        int target = 19;
        int ans = linearSearch(nums, target);

        if (ans == -1) {
            System.out.println("Not found");
        } else if (ans == -2) {
            System.out.println("Empty / NULL array");
        } else {
            System.out.println("Found at index: " + ans);
        }

        // --------------------------------------------------------------------
        // 2. LINEAR SEARCH RETURNING ELEMENT VALUE & BOOLEAN
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Linear Search (Element & Boolean) Output ---");
        System.out.println("Element search (LS): " + LS(nums, target));
        System.out.println("Boolean search (LS_Bool): " + LS_Bool(nums, target));

        // --------------------------------------------------------------------
        // 3. LINEAR SEARCH RETURNING BOXED 'Integer' (COUNTERPART EXAMPLE)
        // --------------------------------------------------------------------
        // Implements the clean 'null' sentinel approach noted in your comments below.
        System.out.println("\n--- 3. Boxed Integer Linear Search Output ---");
        System.out.println("Boxed search for 19 (not found): " + LS_Boxed(nums, 19));
        System.out.println("Boxed search for 5 (found):      " + LS_Boxed(nums, 5));
    }

    // ------------------------------------------------------------------------
    // A. RETURN INDEX IF FOUND, -1 IF NOT FOUND, -2 IF EMPTY/NULL ARRAY
    // ------------------------------------------------------------------------
    // Search in the array: return the index if item found, else return -1.
    static int linearSearch(int[] arr, int target) {
        if (arr == null || arr.length == 0) {
            return -2;
        }

        // Run for loop
        for (int index = 0; index < arr.length; index++) {
            // Check element at every index if it is equal to target
            int element = arr[index];
            if (element == target) {
                return index;
            }
        }

        // This line will execute if none of the return statements above have executed -> target not found
        return -1; // As index value can't be negative, hence no conflict with return index.
    }

    // ------------------------------------------------------------------------
    // B. RETURN ELEMENT VALUE IF FOUND, ELSE Integer.MAX_VALUE SENTINEL
    // ------------------------------------------------------------------------
    // Linear search and return element
    static int LS(int[] arr, int target) {
        if (arr == null) {
            return Integer.MAX_VALUE;
        }

        for (int element : arr) {
            if (element == target) {
                return element;
            }
        }

        // return -1; --> if element is -1 then it conflicts with return -1 and return element
        // Target not found
        return Integer.MAX_VALUE;
    }

    // ------------------------------------------------------------------------
    // C. RETURN BOOLEAN (true IF FOUND, false IF NOT FOUND)
    // ------------------------------------------------------------------------
    // Linear search and return true and false
    static boolean LS_Bool(int[] arr, int target) {
        if (arr == null) {
            return false;
        }

        for (int element : arr) {
            if (element == target) {
                return true;
            }
        }
        return false;
    }

    // ------------------------------------------------------------------------
    // D. RETURN BOXED 'Integer' (null IF NOT FOUND - COUNTERPART EXAMPLE)
    // ------------------------------------------------------------------------
    static Integer LS_Boxed(int[] arr, int target) {
        if (arr == null) {
            return null;
        }
        for (int element : arr) {
            if (element == target) {
                return element;
            }
        }
        return null;
    }
}

/*
 * ============================================================================
 * PERSONAL LINEAR SEARCH & COMPLEXITY NOTES (PRESERVED):
 * ============================================================================
 * Linear Search
 *
 * Time complexity: -> how time grows as input grows.
 *     Best case: O(1)   [Note: Originally written as O(N) below, swapped with worst case]
 *     Worst case: O(N)  [Note: Originally written as O(1) below, swapped with best case]
 *
 * Space complexity: O(1)
 *
 * LS: Search one by one.
 *
 * // LS() --> better approach:
 * static Integer LS(int[] arr, int target) {
 *     for (int element : arr) {
 *         if (element == target) {
 *             return element;
 *         }
 *     }
 *     return null;
 * }
 * ============================================================================
 */

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Best Case vs. Worst Case Time Complexity Labels:
 *    In your bottom note, Best Case and Worst Case were accidentally swapped:
 *      - Best Case  = O(1) (target is at index 0 -> only 1 comparison needed).
 *      - Worst Case = O(N) (target is at the very last index or absent -> N comparisons).
 *
 * 2. Null Array vs. Empty Array (arr == null vs. arr.length == 0):
 *    Checking only 'if (arr.length == 0)' throws a NullPointerException if someone
 *    passes 'null' (int[] nums = null;). Always check 'arr == null || arr.length == 0'
 *    with 'arr == null' first (short-circuit OR).
 *
 * 3. Sentinel Collision with Integer.MAX_VALUE:
 *    Returning 'Integer.MAX_VALUE' when not found solves the '-1' collision,
 *    but still collides if the array itself contains 2147483647. Returning a
 *    boxed 'Integer' (which returns 'null' when absent) avoids all integer collisions.
 * ============================================================================
 */