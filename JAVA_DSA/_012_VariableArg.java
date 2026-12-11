package Java.JAVA_DSA;

import java.util.Arrays;

/**
 * ============================================================================
 * VARIABLE ARGUMENTS (VARARGS) & VARARGS METHOD OVERLOADING IN JAVA
 * ============================================================================
 * 1. Varargs Syntax (type ...name): Allows a method to accept zero or more
 *    arguments of the same data type when the exact count isn't known upfront.
 * 2. Internal Representation: Inside the method body, the varargs parameter
 *    (e.g., int ...v) is treated as a standard array (int[] v), supporting
 *    v.length, enhanced for-loops, and Arrays.toString(v).
 * 3. Parameter Placement Rule: A method can have AT MOST ONE varargs parameter,
 *    and it MUST always be the very last parameter in the parameter list.
 * 4. Overloading with Varargs: Varargs methods can be overloaded with different
 *    types (int... vs. String...), resolved at compile time based on arguments.
 * ============================================================================
 */
public class _012_VariableArg {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. CALLING VARARGS WITH ZERO ARGUMENTS (EMPTY ARRAY)
        // --------------------------------------------------------------------
        System.out.println("--- 1. Zero-Argument Varargs Output ---");
        func(); // Passes 0 arguments -> 'v' becomes an empty int[0] array: []

        // --------------------------------------------------------------------
        // 2. OVERLOADED VARARGS METHODS (int... VS. String...)
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Overloaded Varargs Output ---");
        fun(1, 2, 3, 4, 5, 6, 7, 7, 8, 9); // Calls method fun with int args
        fun("Kislay", "Anand");            // Calls method fun with String args

        // --------------------------------------------------------------------
        // 3. MIXING FIXED PARAMETERS WITH VARARGS
        // --------------------------------------------------------------------
        System.out.println("\n--- 3. Multiple Fixed + Varargs Output ---");
        multiple(3, 4, "Kislay", "Anand", " "); // Multiple arguments
    }

    // ------------------------------------------------------------------------
    // A. BASIC INT VARARGS METHOD
    // ------------------------------------------------------------------------
    // Variable Arguments (Varargs) -> Allows a method to accept a variable number
    // of arguments of the same type, useful when the number of arguments is not known in advance.
    static void func(int ...v) {
        System.out.println(Arrays.toString(v));
    }

    // ------------------------------------------------------------------------
    // B. OVERLOADED VARARGS METHODS (COMPILE-TIME RESOLUTION)
    // ------------------------------------------------------------------------
    // Method overloading
    static void fun(int ...v) {
        System.out.println("Integer fun");
        System.out.println(Arrays.toString(v));
    }

    static void fun(String ...s) {
        System.out.println("String fun");
        System.out.println(Arrays.toString(s));
    }

    // 'v' is a name we have used, and is treated like an array within the method.
    // As it is mentioned 'int ...v', i.e., 'v' takes an array of integers.
    // We can use any name instead of 'v', like 'int ...numbers' or 'int ...values';
    // it is just a convention to use 'v' for variable arguments.

    // ------------------------------------------------------------------------
    // C. MIXING NORMAL PARAMETERS WITH VARARGS (VARARGS MUST BE LAST)
    // ------------------------------------------------------------------------
    static void multiple(int a, int b, String ...v) { // Variable-length args always at the end
        System.out.println("Fixed ints: a = " + a + ", b = " + b);
        System.out.println("Varargs Strings (count = " + v.length + "): " + Arrays.toString(v));
    }
}

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Empty Call Ambiguity with Overloaded Varargs:
 *    Because BOTH fun(int ...v) and fun(String ...s) exist in this class,
 *    calling 'fun();' with zero arguments causes a compilation error:
 *    "reference to fun is ambiguous" (Java cannot tell whether to pass an empty
 *    int[] or an empty String[]). That is why you rightly used 'func();' above!
 *
 * 2. Varargs Must Be the Last Parameter & Only One Is Allowed:
 *    - static void bad(String ...v, int a)       // COMPILATION ERROR: varargs must be last
 *    - static void bad(int ...a, String ...b)    // COMPILATION ERROR: only one varargs allowed
 *
 * 3. Passing 'null' Directly to a Varargs Method:
 *    Passing a single 'null' (e.g., func(null)) passes a null array reference
 *    (v == null), NOT an array containing null ([null]), which will throw a
 *    NullPointerException if you check v.length without guarding against null.
 * ============================================================================
 */