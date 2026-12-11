package Java.JAVA_DSA;

import java.util.Arrays;

/**
 * ============================================================================
 * LINEAR SEARCH IN A 2D (AND JAGGED) ARRAY & PRINTING ARRAY REFERENCES
 * ============================================================================
 * 1. 2D Linear Search: Uses nested loops—outer loop iterates over rows
 *    ('0' to 'arr.length - 1') and inner loop iterates over columns in that
 *    specific row ('0' to 'arr[row].length - 1').
 * 2. Returning Coordinates ({row, col}): Because Java methods can only return
 *    one value, 2D search returns a 2-element array 'new int[]{row, column}'
 *    when found, or 'new int[]{-1, -1}' when not found.
 * 3. Why Printing int[] Directly Outputs [I@xxxxxx: Arrays do not override
 *    Object.toString(), so printing an array reference prints its JVM class
 *    descriptor ('[I' = 1D int array) + '@' + hex hashcode. Always wrap with
 *    Arrays.toString(...) to display elements.
 * 4. Time & Space Complexity: O(R * C) worst-case time (where R = rows, C = max
 *    columns), O(1) best-case time, and O(1) auxiliary space.
 * ============================================================================
 */
public class _019Q4_Search2DArray {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. LINEAR SEARCH IN A JAGGED 2D ARRAY (BOOLEAN & COORDINATE RETURN)
        // --------------------------------------------------------------------
        System.out.println("--- 1. 2D Array Linear Search Output ---");
        int[][] nums = {
            {1, 2, 3},
            {4, 5},
            {7, 8, 9, 34}
        };
        System.out.println("Is 34 present (boolean):    " + search(nums, 34));
        System.out.println("Coordinates of 34 {r, c}:   " + Arrays.toString(searchArr(nums, 34)));
        System.out.println("Coordinates of 99 (absent): " + Arrays.toString(searchArr(nums, 99)));

        // --------------------------------------------------------------------
        // 2. MAXIMUM ELEMENT IN A 2D JAGGED ARRAY (COUNTERPART EXAMPLE)
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Max Element in 2D Array Output ---");
        System.out.println("Maximum value in 2D array:  " + maxIn2D(nums));
    }

    // ------------------------------------------------------------------------
    // A. 2D LINEAR SEARCH RETURNING BOOLEAN (true / false)
    // ------------------------------------------------------------------------
    static boolean search(int[][] arr, int target) {
        if (arr == null) {
            return false;
        }

        for (int row = 0; row < arr.length; row++) {
            for (int column = 0; column < arr[row].length; column++) {
                if (target == arr[row][column]) {
                    return true;
                }
            }
        }
        return false;
    }

    // ------------------------------------------------------------------------
    // B. 2D LINEAR SEARCH RETURNING {row, column} COORDINATES OR {-1, -1}
    // ------------------------------------------------------------------------
    // Format of return value: {row, column}
    static int[] searchArr(int[][] arr, int target) {
        if (arr == null) {
            return new int[]{-1, -1};
        }

        for (int row = 0; row < arr.length; row++) {
            for (int column = 0; column < arr[row].length; column++) {
                if (target == arr[row][column]) {
                    return new int[]{row, column};
                }
            }
        }
        return new int[]{-1, -1};
    }

    // ------------------------------------------------------------------------
    // C. FINDING MAXIMUM ELEMENT IN A 2D ARRAY (COUNTERPART EXAMPLE)
    // ------------------------------------------------------------------------
    static int maxIn2D(int[][] arr) {
        int max = Integer.MIN_VALUE;
        for (int[] row : arr) {
            for (int element : row) {
                if (element > max) {
                    max = element;
                }
            }
        }
        return max;
    }
}

/*
 * ============================================================================
 * PERSONAL ARRAY REFERENCE PRINTING & TYPE DESCRIPTOR NOTES (PRESERVED):
 * ============================================================================
 * Printing arrays directly in Java:
 *
 * System.out.println(searchArr(nums, 34));
 *
 * Output:
 * [I@4c40b76e
 *
 * Reason:
 * searchArr() returns an int[] array. Java prints the array object's
 * reference value instead of its contents.
 *
 * Breakdown:
 * [        -> array (1D; '[[' would mean 2D array)
 * I        -> int type
 * @        -> separator
 * 4c40b76e -> hash/reference value
 *
 * Type checking:
 * searchArr(nums, 34)                        -> int[]
 * searchArr(nums, 34).getClass().getName()   -> [I
 * searchArr(nums, 34).getClass().getSimpleName() -> int[]
 *
 * To print actual values use:
 * Arrays.toString(searchArr(nums, 34))
 *
 * Example:
 * return new int[]{2, 3};
 *
 * Output:
 * [2, 3]
 *
 * Flow:
 * searchArr() -> int[]
 *             -> printed directly  -> [I@xxxxxx
 *             -> Arrays.toString() -> [2, 3]
 * ============================================================================
 */

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Why 'return {-1, -1};' Fails to Compile Without 'new int[]':
 *    Shorthand array initializer '{row, column}' is ONLY valid on the same
 *    line as a variable declaration (int[] ans = {row, column};). Inside a
 *    return statement, you MUST write 'return new int[]{row, column};' so the
 *    compiler knows the array type being allocated on the Heap.
 *
 * 2. Jagged Array Inner Loop Bound (arr[row].length):
 *    Because your 'nums' array is jagged (row 0 has 3 items, row 1 has 2 items,
 *    row 2 has 4 items), always use 'column < arr[row].length'. Using
 *    'arr[0].length' would skip '34' in row 2 and crash on row 1!
 *
 * 3. Null Inner Rows in 2D Arrays:
 *    A 2D array in Java can contain a null row (e.g., { {1, 2}, null, {3, 4} }).
 *    In production code, adding 'if (arr[row] == null) continue;' prevents a
 *    NullPointerException when accessing 'arr[row].length'.
 * ============================================================================
 */