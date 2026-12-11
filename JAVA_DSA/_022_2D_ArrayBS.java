package Java.JAVA_DSA;

import java.util.Arrays;

/**
 * ============================================================================
 * BINARY SEARCH IN 2D MATRICES (ROW/COL-WISE SORTED & STRICTLY SORTED)
 * ============================================================================
 * 1. Staircase Search (Row-Wise & Column-Wise Sorted Matrix):
 *    - Start at the top-right corner: row 'r = 0', col 'c = cols - 1'.
 *    - If 'matrix[r][c] == target': return {r, c}.
 *    - If 'matrix[r][c] < target': every element left of 'c' in row 'r' is even
 *      smaller, so eliminate row 'r' ('r++').
 *    - If 'matrix[r][c] > target': every element below 'r' in column 'c' is
 *      even larger, so eliminate column 'c' ('c--').
 *    - Complexity: O(R + C) time (at most R + C steps), O(1) space.
 * 2. Strictly Sorted Matrix (Counterpart — First Element of Row > Last of Prev):
 *    - Treat the R x C grid as a flattened 1D sorted array of length R * C and
 *      run standard Binary Search in O(log(R * C)) time using:
 *      'row = mid / cols' and 'col = mid % cols'.
 * ============================================================================
 */
public class _022_2D_ArrayBS {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. STAIRCASE SEARCH IN ROW-WISE & COLUMN-WISE SORTED MATRIX
        // --------------------------------------------------------------------
        System.out.println("--- 1. Row & Column-Wise Sorted Matrix Search Output ---");
        // Searching in Matrix --> row and column wise sorted
        int[][] arr = {
            {10, 20, 30, 40},
            {15, 25, 35, 45},
            {28, 29, 37, 49},
            {33, 34, 38, 50}
        };
        System.out.println("Position of 49: " + Arrays.toString(search(arr, 49)));
        System.out.println("Position of 33 (col 0 edge case): " + Arrays.toString(search(arr, 33)));

        // --------------------------------------------------------------------
        // 2. STRICTLY SORTED 2D MATRIX BINARY SEARCH (COUNTERPART EXAMPLE)
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Strictly Sorted Matrix O(log(R*C)) Search Output ---");
        int[][] strictlySorted = {
            {1,  3,  5,  7},
            {10, 11, 16, 20},
            {23, 30, 34, 60}
        };
        System.out.println("Position of 16: " + Arrays.toString(searchStrictlySorted(strictlySorted, 16)));
    }

    // ------------------------------------------------------------------------
    // A. STAIRCASE SEARCH: ROW-WISE & COLUMN-WISE SORTED MATRIX -> O(R + C)
    // ------------------------------------------------------------------------
    static int[] search(int[][] matrix, int target) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return new int[]{-1, -1};
        }

        int r = 0;
        int c = matrix[0].length - 1; // Works for both square (N x N) and rectangular (R x C) matrices

        // Note: Fixed 'c > 0' -> 'c >= 0' so column 0 elements (like 10, 15, 28, 33) are not skipped!
        while (r < matrix.length && c >= 0) {
            if (matrix[r][c] == target) {
                return new int[]{r, c};
            }
            if (matrix[r][c] < target) {
                r++;
            } else {
                c--;
            }
        }
        return new int[]{-1, -1};
    }

    // ------------------------------------------------------------------------
    // B. STRICTLY SORTED MATRIX SEARCH (COUNTERPART EXAMPLE) -> O(log(R * C))
    // ------------------------------------------------------------------------
    // Works when every row is sorted AND matrix[i][0] > matrix[i-1][cols - 1].
    static int[] searchStrictlySorted(int[][] matrix, int target) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return new int[]{-1, -1};
        }

        int rows = matrix.length;
        int cols = matrix[0].length;
        int start = 0;
        int end = rows * cols - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;
            int midElement = matrix[mid / cols][mid % cols]; // Convert 1D index to 2D (row, col)

            if (midElement == target) {
                return new int[]{mid / cols, mid % cols};
            } else if (midElement < target) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return new int[]{-1, -1};
    }
}

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Bug Fix: 'c >= 0' vs. 'c > 0' in While Condition:
 *    In your original loop 'while (r < matrix.length && c > 0)', the loop
 *    terminated as soon as 'c' reached 0—missing every element in the very
 *    first column (10, 15, 28, 33)! Always use 'c >= 0' so column 0 is checked.
 *
 * 2. Rectangular (R x C) vs. Square (N x N) Matrices:
 *    Initializing 'int c = matrix.length - 1;' only works for square matrices
 *    (where rows == cols). Initializing 'int c = matrix[0].length - 1;' works
 *    for both square and rectangular matrices without ArrayIndexOutOfBoundsException.
 *
 * 3. Alternative Valid Starting Corner:
 *    You can also start at the bottom-left corner ('r = rows - 1, c = 0') and
 *    move right ('c++') when smaller or up ('r--') when larger—never start at
 *    top-left (0, 0) or bottom-right (R-1, C-1) because both directions increase
 *    or decrease together, making elimination impossible!
 * ============================================================================
 */