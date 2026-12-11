package Java.JAVA_DSA;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * ============================================================================
 * 2D (MULTIDIMENSIONAL) ARRAYLIST IN JAVA: LIST OF LISTS
 * ============================================================================
 * 1. Declaration: ArrayList<ArrayList<Integer>> creates an outer ArrayList where
 *    each element holds a reference to an inner ArrayList<Integer> (a row).
 * 2. Mandatory Inner Initialization: Initially, the outer 'list' is empty
 *    (size = 0). You MUST explicitly add inner 'new ArrayList<>()' instances
 *    before calling 'list.get(i).add(...)'.
 * 3. 2D Access & Mutation:
 *    - Read element  : list.get(row).get(col)
 *    - Update element: list.get(row).set(col, newValue)
 *    - Add to row    : list.get(row).add(value)
 * 4. Dynamic Jagged Structure: Unlike fixed 2D arrays, both the number of rows
 *    and the number of columns in each row can grow or shrink independently.
 * ============================================================================
 */
public class _018_MultiDimArrayList {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. DECLARATION & INNER ARRAYLIST INITIALIZATION
        // --------------------------------------------------------------------
        System.out.println("--- 1. Initializing 2D ArrayList (3 Rows) ---");
        Scanner in = new Scanner(System.in);
        ArrayList<ArrayList<Integer>> list = new ArrayList<>();

        // Initialization: Must create an inner ArrayList for each row first
        for (int i = 0; i < 3; i++) {
            list.add(new ArrayList<>());
        }

        // --------------------------------------------------------------------
        // 2. ADDING ELEMENTS INTO EACH ROW VIA USER INPUT
        // --------------------------------------------------------------------
        System.out.println("Enter 9 integers (3 rows x 3 columns):");
        // Add elements
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                list.get(i).add(in.nextInt());
            }
        }

        // --------------------------------------------------------------------
        // 3. PRINTING THE 2D ARRAYLIST
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Printing Full 2D ArrayList ---");
        System.out.println(list);

        // --------------------------------------------------------------------
        // 4. ELEMENT ACCESS, UPDATE & JAGGED ROW (COUNTERPART EXAMPLE)
        // --------------------------------------------------------------------
        System.out.println("\n--- 3. Individual Access, Update & Jagged Row ---");
        System.out.println("Element at row 1, col 2: " + list.get(1).get(2));

        list.get(0).set(0, 999); // Updates row 0, col 0 to 999
        list.get(2).add(777);    // Dynamically appends an extra 4th column to row 2 (jagged!)

        for (int i = 0; i < list.size(); i++) {
            System.out.println("Row " + i + " (size " + list.get(i).size() + "): " + list.get(i));
        }

        in.close();
    }
}

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Skipping the Inner Initialization Loop Causes IndexOutOfBoundsException:
 *    When you write 'ArrayList<ArrayList<Integer>> list = new ArrayList<>();',
 *    its size is 0 (no rows exist yet). Calling 'list.get(0).add(5)' directly
 *    without first running 'list.add(new ArrayList<>())' crashes at runtime with
 *    java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0.
 *
 * 2. Sharing the Same Inner List Reference Across Rows:
 *    Never create ONE inner list outside the loop and add it multiple times:
 *        // ArrayList<Integer> row = new ArrayList<>();
 *        // for (int i = 0; i < 3; i++) list.add(row); // BUG: all 3 rows point to same list!
 *    Always call 'new ArrayList<>()' inside the loop so each row is independent.
 *
 * 3. Use list.size() and list.get(i).size() for Jagged 2D Lists:
 *    Because rows in a 2D ArrayList can have different lengths, always bound
 *    your inner loop with 'j < list.get(i).size()' rather than a hardcoded column count.
 * ============================================================================
 */