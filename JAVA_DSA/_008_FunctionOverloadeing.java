package Java.JAVA_DSA;

/**
 * ============================================================================
 * FUNCTION (METHOD) OVERLOADING & COMPILE-TIME POLYMORPHISM
 * ============================================================================
 * 1. Function Overloading: Defining multiple methods in the same class with the
 *    exact same name but different parameter lists (different number, data type,
 *    or sequence/order of parameters).
 * 2. Compile-Time Polymorphism (Static Binding): The Java compiler resolves which
 *    overloaded method to invoke at compile time by matching the method signature
 *    (method name + parameter types) against the arguments passed.
 * 3. What Does NOT Count: Changing ONLY the return type or parameter variable
 *    names does NOT overload a method and causes a compilation error.
 * ============================================================================
 */
public class _008_FunctionOverloadeing {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. CALLING OVERLOADED METHODS (DIFFERENT TYPES & PARAMETER COUNTS)
        // --------------------------------------------------------------------
        // Overloaded functions with different parameters -> happens at compile time.
        // i.e., the compiler determines which function to call based on the arguments passed during the function call.
        System.out.println("--- 1. Overloading by Type & Count Output ---");
        fun(10);
        fun("Hello");
        fun(20, "World");

        // --------------------------------------------------------------------
        // 2. OVERLOADING BY PARAMETER ORDER (COUNTERPART EXAMPLE)
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Overloading by Parameter Order Output ---");
        fun("Java", 99);
    }

    // ------------------------------------------------------------------------
    // A. OVERLOADED METHOD 1: SINGLE 'int' PARAMETER
    // ------------------------------------------------------------------------
    static void fun(int a) {
        System.out.println("First Function: " + a);
    }

    // ------------------------------------------------------------------------
    // B. OVERLOADED METHOD 2: SINGLE 'String' PARAMETER (DIFFERENT TYPE)
    // ------------------------------------------------------------------------
    static void fun(String s) {
        System.out.println("Second Function: " + s);
    }

    // ------------------------------------------------------------------------
    // C. OVERLOADED METHOD 3: TWO PARAMETERS (int, String) (DIFFERENT COUNT)
    // ------------------------------------------------------------------------
    static void fun(int a, String s) {
        System.out.println("Third Function: " + a + " " + s);
    }

    // ------------------------------------------------------------------------
    // D. OVERLOADED METHOD 4: TWO PARAMETERS (String, int) (DIFFERENT ORDER)
    // ------------------------------------------------------------------------
    static void fun(String s, int a) {
        System.out.println("Fourth Function (Swapped Order): " + s + " " + a);
    }
}

/*
 * ============================================================================
 * PERSONAL FUNCTION OVERLOADING NOTES (PRESERVED):
 * ============================================================================
 * Function Overloading ->
 * The ability to create multiple methods with the same name but different
 * parameters (number, type, or order of parameters) within the same class.
 * It allows for better code readability and flexibility in method usage.
 * ============================================================================
 */

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Changing Only the Return Type Fails to Compile:
 *    Method signature in Java consists ONLY of (methodName + parameterTypes).
 *    Return type is NOT part of the signature:
 *        static void fun(int a) { ... }
 *        // static int fun(int a) { return a; } // COMPILATION ERROR: method fun(int) is already defined!
 *
 * 2. Ambiguous Method Call with Type Promotion:
 *    If you define 'void calc(int a, long b)' and 'void calc(long a, int b)' and
 *    call 'calc(10, 20)', the compiler throws an "ambiguous method call" error
 *    because both methods require widening one 'int' to 'long'.
 *
 * 3. Overloading with Varargs (int... v):
 *    Calling 'fun()' with zero arguments when both 'fun(int... v)' and
 *    'fun(String... s)' exist causes an ambiguity compilation error because
 *    empty arguments match both varargs signatures equally.
 * ============================================================================
 */