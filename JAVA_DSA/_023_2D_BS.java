package Java.JAVA_DSA;

import java.util.Arrays;

/**
 * ============================================================================
 * BINARY SEARCH IN A STRICTLY SORTED 2D MATRIX (ROW-REDUCTION & FLATTENED 1D)
 * ============================================================================
 * 1. Strictly Sorted Matrix Definition: Every row is sorted ascending AND the
 *    first element of every row is greater than the last element of the
 *    previous row (matrix[r][0] > matrix[r - 1][cols - 1]).
 * 2. Two-Step Row-Reduction Approach (Kunal Kushwaha's Algorithm):
 *    - Step 1: Binary search on the middle column 'cMid = cols / 2' across
 *      rows until only 2 candidate rows remain ('while (rStart < rEnd - 1)').
 *    - Step 2: Check 'cMid' in both remaining rows, then run standard 1D
 *      Binary Search on whichever of the 4 horizontal quadrants can hold target.
 * 3. Alternative Flattened 1D Approach (Counterpart):
 *    - Treat the R x C matrix as a virtual 1D sorted array of size R * C and map
 *      1D index 'mid' to 2D coordinates via 'row = mid / cols', 'col = mid % cols'.
 * 4. Time & Space Complexity: O(log R + log C) = O(log(R * C)) time, O(1) space.
 * ============================================================================
 */
public class _023_2D_BS {
    // Strictly sorted matrix

    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. ROW-REDUCTION BINARY SEARCH ON STRICTLY SORTED MATRIX
        // --------------------------------------------------------------------
        System.out.println("--- 1. Row-Reduction 2D Binary Search Output ---");
        int[][] arr = {
            {1, 2, 3, 4},
            {5, 6, 7, 9},
            {10, 11, 12, 13},
            {14, 15, 16, 17}
        };
        System.out.println("Position of 9 (Row-Reduction):  " + Arrays.toString(search(arr, 9)));

        // --------------------------------------------------------------------
        // 2. FLATTENED 1D BINARY SEARCH ON STRICTLY SORTED MATRIX (COUNTERPART)
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Flattened 1D Index Mapping Search Output ---");
        System.out.println("Position of 9 (Flattened 1D):   " + Arrays.toString(searchFlattened(arr, 9)));
        System.out.println("Position of 15 (Flattened 1D):  " + Arrays.toString(searchFlattened(arr, 15)));
    }

    // ------------------------------------------------------------------------
    // A. HELPER: 1D BINARY SEARCH ON A SINGLE ROW WITHIN [cStart, cEnd]
    // ------------------------------------------------------------------------
    static int[] BS(int[][] matrix, int row, int cStart, int cEnd, int target) {
        while (cStart <= cEnd) {
            int mid = cStart + (cEnd - cStart) / 2;
            if (matrix[row][mid] == target) {
                return new int[]{row, mid};
            }
            if (matrix[row][mid] < target) {
                cStart = mid + 1;
            } else {
                cEnd = mid - 1;
            }
        }
        return new int[]{-1, -1};
    }

    // ------------------------------------------------------------------------
    // B. STRICTLY SORTED MATRIX SEARCH (ROW-REDUCTION + 4-QUADRANT SEARCH)
    // ------------------------------------------------------------------------
    static int[] search(int[][] matrix, int target) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return new int[]{-1, -1};
        }

        int rows = matrix.length;
        int cols = matrix[0].length; // Be cautious: matrix might be empty

        if (rows == 1) {
            // Note: Fixed '-1' -> 'cols - 1' so a 1-row matrix searches all columns!
            return BS(matrix, 0, 0, cols - 1, target);
        }

        int rStart = 0;
        int rEnd = rows - 1;
        int cMid = cols / 2;

        // Run the loop till 2 rows are remaining
        while (rStart < (rEnd - 1)) {
            int mid = rStart + (rEnd - rStart) / 2;
            if (matrix[mid][cMid] == target) {
                return new int[]{mid, cMid};
            }
            if (matrix[mid][cMid] < target) {
                rStart = mid;
            } else {
                rEnd = mid;
            }
        }

        // Now we have 2 rows (rStart and rStart + 1)
        // Check whether the target is in the middle column of these 2 rows
        if (matrix[rStart][cMid] == target) {
            return new int[]{rStart, cMid};
        }
        if (matrix[rStart + 1][cMid] == target) {
            return new int[]{rStart + 1, cMid};
        }

        // Search in 1st half (row rStart, left of cMid)
        if (cMid - 1 >= 0 && target <= matrix[rStart][cMid - 1]) {
            return BS(matrix, rStart, 0, cMid - 1, target);
        }
        // Search in 2nd half (row rStart, right of cMid)
        if (cMid + 1 < cols && target >= matrix[rStart][cMid + 1] && target <= matrix[rStart][cols - 1]) {
            return BS(matrix, rStart, cMid + 1, cols - 1, target);
        }
        // Search in 3rd half (row rStart + 1, left of cMid)
        if (cMid - 1 >= 0 && target <= matrix[rStart + 1][cMid - 1]) {
            return BS(matrix, rStart + 1, 0, cMid - 1, target);
        } else {
            // Search in 4th half (row rStart + 1, right of cMid)
            if (cMid + 1 < cols && target >= matrix[rStart + 1][cMid + 1]) {
                return BS(matrix, rStart + 1, cMid + 1, cols - 1, target);
            }
        }
        return new int[]{-1, -1};
    }

    // ------------------------------------------------------------------------
    // C. FLATTENED 1D BINARY SEARCH (SIMPLER COUNTERPART) -> O(log(R * C))
    // ------------------------------------------------------------------------
    static int[] searchFlattened(int[][] matrix, int target) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return new int[]{-1, -1};
        }

        int rows = matrix.length;
        int cols = matrix[0].length;
        int start = 0;
        int end = rows * cols - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;
            int r = mid / cols;
            int c = mid % cols;

            if (matrix[r][c] == target) {
                return new int[]{r, c};
            }
            if (matrix[r][c] < target) {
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
 * 1. Bug Fix in Single-Row Matrix Case (rows == 1):
 *    In your original code:
 *        if (rows == 1) { return BS(matrix, 0, 0, -1, target); }
 *    Passing '-1' as 'cEnd' caused 'while (cStart <= cEnd)' (0 <= -1) to skip
 *    immediately and always return {-1, -1}! Passing 'cols - 1' fixes it.
 *
 * 2. Single-Column Matrix Edge Case (cols == 1):
 *    When 'cols == 1', 'cMid = 1 / 2 = 0'. Without guarding 'cMid - 1 >= 0' and
 *    'cMid + 1 < cols', evaluating 'matrix[rStart][cMid - 1]' accesses index -1
 *    and throws ArrayIndexOutOfBoundsException.
 *
 * 3. Integer Overflow in Flattened 1D Approach:
 *    In 'searchFlattened', for huge matrices where 'rows * cols' approaches
 *    Integer.MAX_VALUE, compute 'end = rows * cols - 1' carefully (or use the
 *    row-reduction approach in Section B, which never multiplies rows * cols).
 * ============================================================================
 */