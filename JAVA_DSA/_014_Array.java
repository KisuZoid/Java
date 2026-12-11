package Java.JAVA_DSA;

import java.util.Scanner;
import java.util.Arrays;

/**
 * ============================================================================
 * 1D ARRAYS IN JAVA: DECLARATION, INPUT, TRAVERSAL & HEAP MEMORY
 * ============================================================================
 * 1. Array: A fixed-size, index-based (0 to length - 1) data structure that
 *    stores homogeneous elements (all of the exact same data type).
 * 2. Memory Model: The reference variable lives on the Stack, while the actual
 *    array object is dynamically allocated on the Heap at runtime via 'new'.
 *    (Unlike C/C++, Java arrays are not guaranteed to be contiguous in physical
 *    memory—this depends on the JVM implementation.)
 * 3. Default Values: Uninitialized array slots automatically receive default
 *    values (0 for int, 0.0 for double, false for boolean, null for objects).
 * 4. Traversal Ways: Standard index 'for' loop, enhanced 'for-each' loop, and
 *    Arrays.toString(arr) for clean single-line printing.
 * ============================================================================
 */
public class _014_Array {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. ARRAY DECLARATION & DEFAULT VALUES (COUNTERPART EXAMPLE)
        // --------------------------------------------------------------------
        System.out.println("--- 1. Default Values on Heap Allocation ---");
        Scanner input = new Scanner(System.in);

        int[] arr = new int[5]; // Allocates 5 int slots on Heap, initialized to 0 by default
        System.out.println("Before input (default values): " + Arrays.toString(arr));

        // --------------------------------------------------------------------
        // 2. TAKING USER INPUT INTO THE ARRAY
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Enter 5 Integers ---");
        // Index starts from 0 to 4 (arr.length - 1)
        for (int i = 0; i < arr.length; i++) {
            arr[i] = input.nextInt();
        }

        // --------------------------------------------------------------------
        // 3. PRINTING ARRAY: STANDARD FOR LOOP, ENHANCED FOR-EACH & Arrays.toString
        // --------------------------------------------------------------------
        System.out.println("\n--- 3A. Standard For Loop Output ---");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println(); // Moves to new line after inline print

        // Enhanced for loop
        System.out.println("\n--- 3B. Enhanced For-Each Loop Output ---");
        for (int num : arr) {
            System.out.println(num);
        }

        // Using Arrays.toString() method
        System.out.println("\n--- 3C. Arrays.toString() Output ---");
        System.out.println(Arrays.toString(arr));

        input.close();
    }
}

/*
 * ============================================================================
 * PERSONAL ARRAY & MEMORY NOTES (PRESERVED):
 * ============================================================================
 * Notes:
 *
 * Array: A data structure that can hold a fixed number of values of the same type.
 *
 * Syntax:
 * datatype[] variableName = new datatype[size];
 *
 * int[] arr = new int[5];
 *
 * or
 *
 * int[] arr = {1, 2, 3, 4, 5};
 *
 * Points:
 * 1. Array objects are in heap memory.
 * 2. Reference variables are in stack memory.
 * 3. Dynamic memory allocation (happens at runtime using 'new').
 * 4. Arrays may not be continuous in memory depending on JVM.
 *
 * new:
 * Used to create objects and allocate memory in heap memory.
 *
 * null:
 * Represents absence of value/reference (default value for uninitialized
 * non-primitive reference variables like String[]).
 * ============================================================================
 */

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. ArrayIndexOutOfBoundsException:
 *    Valid indices for an array of size N are strictly 0 to N - 1. Accessing
 *    arr[arr.length] or negative indices (arr[-1]) crashes at runtime with
 *    ArrayIndexOutOfBoundsException.
 *
 * 2. arr.length (Property) vs. str.length() (Method):
 *    For arrays, 'arr.length' is a final field (NO parentheses). Writing
 *    'arr.length()' causes a compilation error ("cannot find symbol").
 *
 * 3. Printing 'arr' Directly Prints a Memory Hashcode:
 *    Writing 'System.out.println(arr);' prints something like '[I@6d06d69c'
 *    (type + @ + hashcode), NOT the elements. Always use Arrays.toString(arr)
 *    or a loop to display array contents.
 *
 * 4. Enhanced For-Each Loop Cannot Modify Array Elements:
 *    In 'for (int num : arr)', 'num' is a local copy of each element. Modifying
 *    'num = 99;' inside a for-each loop does NOT update the original array—use
 *    a standard index 'for' loop when you need to mutate elements.
 * ============================================================================
 */