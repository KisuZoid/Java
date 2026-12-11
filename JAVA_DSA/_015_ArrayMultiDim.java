package Java.JAVA_DSA;

import java.util.Scanner;
import java.util.Arrays;

/**
 * ============================================================================
 * 2D (MULTIDIMENSIONAL) ARRAYS & JAGGED ARRAYS IN JAVA
 * ============================================================================
 * 1. Array of Arrays: In Java, a 2D array (int[][]) is not a single contiguous
 *    grid—it is a 1D array where each element holds a reference to another 1D
 *    array (representing a row).
 * 2. Dimensions & Length:
 *    - 'arr.length' returns the number of rows.
 *    - 'arr[row].length' returns the number of columns in that specific row.
 * 3. Default Values: Uninitialized int[][] elements default to 0, while
 *    String[][] elements default to null.
 * 4. Jagged (Ragged) Arrays: Because each row is an independent 1D array on
 *    the Heap, different rows can have different column lengths (new int[3][]).
 * ============================================================================
 */
public class _015_ArrayMultiDim {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. 2D ARRAY INITIALIZATION & DEFAULT VALUES
        // --------------------------------------------------------------------
        // Assume like matrix
        Scanner in = new Scanner(System.in);

        // Initialization:
        // If we haven't added values => default is 0 for both 1D and 2D arrays in case of int datatype,
        // and for String datatype => null is default for both 1D and 2D arrays.
        int[][] arr = new int[3][2];

        // --------------------------------------------------------------------
        // 2. TAKING USER INPUT INTO THE 2D ARRAY (NESTED LOOPS)
        // --------------------------------------------------------------------
        System.out.println("--- 1. Provide Input (3 rows x 2 columns = 6 integers) ---");
        System.out.println("provide input ");
        for (int row = 0; row < arr.length; row++) {
            for (int column = 0; column < arr[row].length; column++) {
                arr[row][column] = in.nextInt();
            }
        }

        // --------------------------------------------------------------------
        // 3. PRINTING 2D ARRAY: NESTED LOOPS, Arrays.toString & ENHANCED FOR
        // --------------------------------------------------------------------
        // Output Method A: Nested standard for loops
        System.out.println("\n--- 2A. Nested Standard For Loop Output ---");
        for (int row = 0; row < arr.length; row++) {
            for (int column = 0; column < arr[row].length; column++) {
                System.out.print(arr[row][column] + " ");
            }
            System.out.println();
        }

        // Output Method B: Arrays.toString() per row
        System.out.println("\n--- 2B. Arrays.toString(arr[row]) Output ---");
        for (int row = 0; row < arr.length; row++) {
            System.out.println(Arrays.toString(arr[row]));
        }

        // Output Method C: Enhanced for-each loop (each element 'value' is a 1D int[] row)
        System.out.println("\n--- 2C. Enhanced For-Each Loop Output ---");
        for (int[] value : arr) {
            System.out.println(Arrays.toString(value));
        }

        // Output Method D: Single-line deepToString() (Counterpart Example)
        System.out.println("\n--- 2D. Arrays.deepToString(arr) Output ---");
        System.out.println(Arrays.deepToString(arr));

        // --------------------------------------------------------------------
        // 4. JAGGED (RAGGED) 2D ARRAY EXAMPLE (COUNTERPART EXAMPLE)
        // --------------------------------------------------------------------
        // Row size is mandatory at creation, but column size can vary per row.
        System.out.println("\n--- 3. Jagged Array Output (Variable Column Lengths) ---");
        int[][] jagged = {
                {1, 2, 3},
                {4, 5},
                {6, 7, 8, 9}
        };
        for (int[] row : jagged) {
            System.out.println(Arrays.toString(row));
        }

        in.close();
    }
}

/*
 * ============================================================================
 * PERSONAL 2D & JAGGED ARRAY NOTES (PRESERVED):
 * ============================================================================
 *     1 2 3 --> rows
 *     4 5 6
 *     7 8 9
 *     |
 *     column
 *
 *     int[][] arr = new int[i][j]; --> i : number of rows
 *                                      j : number of columns
 *
 * or
 *
 *     int[][] arr = {
 *                 {1, 2, 3},
 *                 {4, 5, 6},
 *                 {7, 8, 9}
 *     };
 *
 *     Even individual rows can have a different number of elements (Jagged Array):
 *
 *     int[][] arr = {
 *                 {1, 2, 3},
 *                 {4, 5},
 *                 {6, 7, 8, 9}
 *     };
 *
 *     arr.length --> gives number of rows
 * ============================================================================
 */

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Row Size Is Mandatory, Column Size Is Optional:
 *    - int[][] a = new int[3][];  // VALID: allocates 3 row references (each defaults to null)
 *    - // int[][] b = new int[][3]; // COMPILATION ERROR: cannot specify column size without row size
 *
 * 2. NullPointerException on Uninitialized Jagged Rows:
 *    If you declare 'int[][] a = new int[3][];', each row 'a[0]', 'a[1]', 'a[2]'
 *    is initially 'null'. Accessing 'a[0][0]' or 'a[0].length' before allocating
 *    each row (e.g., 'a[0] = new int[2];') throws a NullPointerException.
 *
 * 3. Always Use arr[row].length in the Inner Loop (Not arr[0].length or arr.length):
 *    Hardcoding 'column < arr.length' fails on non-square matrices (like 3x2),
 *    and hardcoding 'column < arr[0].length' crashes with ArrayIndexOutOfBoundsException
 *    on jagged arrays where rows have varying column counts.
 *
 * 4. Arrays.toString(arr) vs. Arrays.deepToString(arr):
 *    Calling Arrays.toString(arr) directly on a 2D array prints the memory
 *    addresses of the inner 1D row arrays (e.g., [[I@15db9742, [I@6d06d69c]).
 *    Use Arrays.deepToString(arr) or loop over rows with Arrays.toString(arr[row]).
 * ============================================================================
 */