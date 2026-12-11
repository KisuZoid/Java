package Java.JAVA_DSA;

/**
 * ============================================================================
 * PASS-BY-VALUE IN JAVA: SWAPPING PRIMITIVES, ARRAYS, WRAPPERS & MUTABLE OBJECTS
 * ============================================================================
 * 1. Java Is Strictly Pass-by-Value:
 *    - For primitives (int, double, etc.), Java copies the raw value onto the
 *      called method's Stack frame. Reassigning parameters never alters main().
 *    - For objects & arrays, Java copies the reference (memory address) by value.
 * 2. Mutating Object State vs. Reassigning Reference:
 *    - Mutating internal elements/fields via the copied reference (e.g., arr[0] = arr[1])
 *      modifies the shared Heap object and IS visible in main().
 *    - Reassigning the local reference variable itself (e.g., x = y on Integer)
 *      only changes where the local parameter points, leaving main() unchanged.
 * 3. Wrapper Immutability: Integer, Double, String, etc. are immutable—their
 *    internal value cannot be modified once created.
 * ============================================================================
 */
// Use function to swap two numbers
public class _009_Swap {

    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. SWAPPING PRIMITIVES USING A THIRD VARIABLE (FAILS IN MAIN)
        // --------------------------------------------------------------------
        System.out.println("--- 1. Primitive Swap (With Temp Variable) ---");
        int a = 5, b = 6;
        System.out.println("Before swapping: a = 5, b = 6");
        System.err.print("After swapping using third variable: ");
        swap1(a, b);
        System.out.println("Inside main: a = " + a + ", b = " + b + "\n"); // \n is used to print in new line

        // --------------------------------------------------------------------
        // 2. SWAPPING PRIMITIVES WITHOUT A THIRD VARIABLE (FAILS IN MAIN)
        // --------------------------------------------------------------------
        System.out.println("--- 2. Primitive Swap (Without Temp Variable) ---");
        int c = 5, d = 6;
        System.out.println("Before swapping: c = 5, d = 6");
        System.err.print("After swapping without using third variable: ");
        swap2(c, d);
        System.out.println("Inside main: c = " + c + ", d = " + d);

        /*
         * Above code will not swap the values of a and b because in Java, when we
         * pass primitive data types (like int) to a method, we are passing a copy
         * of the value. So, the changes made to a and b inside the swap1 and swap2
         * methods do not affect the original variables in the main method.
         */

        // --------------------------------------------------------------------
        // 3. SWAPPING USING AN ARRAY (SUCCEEDS VIA MUTATING HEAP ELEMENT)
        // --------------------------------------------------------------------
        System.out.println("\n--- 3. Array Element Swap (Works!) ---");
        int[] arr = {5, 6};
        System.out.println("Before swapping using array: arr[0] = 5, arr[1] = 6");
        swapArray(arr);
        System.out.println("After swapping using array: arr[0] = " + arr[0] + ", arr[1] = " + arr[1]);

        // --------------------------------------------------------------------
        // 4. SWAPPING USING WRAPPER CLASS 'Integer' (STILL FAILS IN MAIN!)
        // --------------------------------------------------------------------
        // Notice: Even with Integer, x = 5 and y = 6 remain unchanged in main()
        // because Integer is IMMUTABLE and Java passes object references by value!
        System.out.println("\n--- 4. Wrapper Class (Integer) Swap ---");
        Integer x = 5, y = 6;
        System.out.println("Before swapping using wrapper class: x = 5, y = 6");
        swapWrapper(x, y);
        System.out.println("After swapping using wrapper class: x = " + x + ", y = " + y);

        // --------------------------------------------------------------------
        // 5. SWAPPING USING A MUTABLE WRAPPER/HOLDER CLASS (COUNTERPART EXAMPLE)
        // --------------------------------------------------------------------
        // Unlike java.lang.Integer, a custom mutable class allows mutating fields.
        System.out.println("\n--- 5. Custom Mutable Holder Class Swap (Works!) ---");
        IntBox box1 = new IntBox(5);
        IntBox box2 = new IntBox(6);
        System.out.println("Before swapping IntBox: box1 = " + box1.value + ", box2 = " + box2.value);
        swapMutableBox(box1, box2);
        System.out.println("After swapping IntBox: box1 = " + box1.value + ", box2 = " + box2.value);
    }

    // ------------------------------------------------------------------------
    // A. SWAP USING AN ARRAY (MUTATES SHARED HEAP ARRAY)
    // ------------------------------------------------------------------------
    static void swapArray(int[] arr) {
        int temp;
        temp = arr[0];
        arr[0] = arr[1];
        arr[1] = temp;
    }

    // ------------------------------------------------------------------------
    // B. SWAP USING WRAPPER CLASS (REASSIGNS LOCAL COPIES OF REFERENCES ONLY)
    // ------------------------------------------------------------------------
    static void swapWrapper(Integer x, Integer y) {
        Integer temp;
        temp = x;
        x = y;
        y = temp;
    }

    // ------------------------------------------------------------------------
    // C. SWAP PRIMITIVES USING THIRD VARIABLE (LOCAL SCOPE ONLY)
    // ------------------------------------------------------------------------
    static void swap1(int a, int b) {
        int temp;
        temp = a;
        a = b;
        b = temp;
        System.out.println("Inside swap1: a = " + a + ", b = " + b);
        // This change will only be valid in this function scope only.
    }

    // ------------------------------------------------------------------------
    // D. SWAP PRIMITIVES WITHOUT THIRD VARIABLE (ARITHMETIC METHOD)
    // ------------------------------------------------------------------------
    static void swap2(int a, int b) {
        a = a + b;
        b = a - b;
        a = a - b;
        System.out.println("Inside swap2: a = " + a + ", b = " + b);
    }

    // ------------------------------------------------------------------------
    // E. SWAP USING CUSTOM MUTABLE HOLDER CLASS (COUNTERPART EXAMPLE)
    // ------------------------------------------------------------------------
    static void swapMutableBox(IntBox b1, IntBox b2) {
        int temp = b1.value;
        b1.value = b2.value;
        b2.value = temp;
    }
}

// ----------------------------------------------------------------------------
// F. SUPPORTING MUTABLE HOLDER CLASS
// ----------------------------------------------------------------------------
class IntBox {
    int value;

    IntBox(int value) {
        this.value = value;
    }
}

/*
 * ============================================================================
 * PERSONAL PASS-BY-VALUE & MEMORY NOTES (PRESERVED):
 * ============================================================================
 * Primitive data types in Java include byte, short, int, long, float, double,
 * char, and boolean. When we pass these types of variables to a method, we are
 * passing a copy of the value. Therefore, any changes made to the parameters
 * inside the method do not affect the original variables outside the method.
 *
 * In contrast, when we pass an array or an object (like a wrapper class) to a
 * method, we are passing a reference to the object. This means that changes
 * made to the object inside the method will affect the original object outside
 * the method, because both the original variable and the parameter in the
 * method refer to the same object in memory.
 *
 * Java has no pass-by-reference; it only has pass-by-value. So, when we pass a
 * and b to the swap1 and swap2 methods, we are passing a copy of the values of
 * a and b. Therefore, any changes made to a and b inside the swap1 and swap2
 * methods do not affect the original variables in the main method.
 *
 * To actually swap the values, we would need to use an array or a mutable
 * holder object to hold the values and pass that to the method.
 * ============================================================================
 */

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Why swapWrapper(Integer x, Integer y) Does NOT Swap in main():
 *    Many learners assume passing 'Integer' swaps values because it's an object.
 *    However:
 *      (a) 'Integer' is IMMUTABLE (there is no x.setValue(...) method).
 *      (b) 'x = y;' inside swapWrapper() only points the local parameter 'x' to
 *          the Integer(6) object—main()'s 'x' still points to Integer(5)!
 *    To swap two numbers via a method in Java, you MUST mutate internal state
 *    using an array (int[] arr) or a custom mutable wrapper (like IntBox).
 *
 * 2. Integer Overflow & Identical Reference Trap in Arithmetic Swap (swap2):
 *    - Adding 'a = a + b;' can overflow Integer.MAX_VALUE if a and b are large.
 *    - If applied to two indices of the same array (arr[i] and arr[j]) where
 *      i == j, 'arr[i] = arr[i] - arr[i]' zeroes out the element! Always prefer
 *      a temporary variable in production code.
 *
 * 3. System.err vs. System.out Ordering:
 *    You used System.err.print(...) alongside System.out.println(...). Because
 *    standard output and standard error use separate buffers, console lines may
 *    occasionally print out of order in some IDEs/terminals.
 * ============================================================================
 */