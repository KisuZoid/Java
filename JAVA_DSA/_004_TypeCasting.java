package Java.JAVA_DSA;

/**
 * ============================================================================
 * TYPE CASTING & TYPE PROMOTION RULES IN EXPRESSIONS
 * ============================================================================
 * 1. Implicit Casting (Widening): Automatically converts a smaller data type
 *    into a larger data type at compile time with zero data loss
 *    (byte -> short -> char -> int -> long -> float -> double).
 * 2. Explicit Casting (Narrowing): Manually converts a larger data type into
 *    a smaller data type using (targetType). Can cause decimal truncation or
 *    value overflow.
 * 3. Type Promotion in Expressions: When evaluating mixed-type expressions,
 *    Java automatically promotes byte, short, and char to 'int', and then
 *    promotes the entire expression to the largest operand type present.
 * ============================================================================
 */
public class _004_TypeCasting {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. IMPLICIT CASTING (WIDENING / AUTOMATIC)
        // --------------------------------------------------------------------
        System.out.println("--- 1. Implicit Casting (Widening) ---");
        int myInt = 9;
        double myDouble = myInt; // Automatic casting: int to double
        System.out.println("Implicit Casting (Widening): " + myDouble); // Output: 9.0

        // --------------------------------------------------------------------
        // 2. EXPLICIT CASTING (NARROWING / MANUAL)
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Explicit Casting (Narrowing) ---");
        double anotherDouble = 9.78;
        int anotherInt = (int) anotherDouble; // Manual casting: double to int
        System.out.println("Explicit Casting (Narrowing): " + anotherInt); // Output: 9

        // --------------------------------------------------------------------
        // 3. AUTOMATIC TYPE PROMOTION IN MIXED EXPRESSIONS
        // --------------------------------------------------------------------
        System.out.println("\n--- 3. Mixed-Type Expression Promotion ---");
        byte b = 42;
        char c = 'a';   // ASCII/Unicode value = 97
        short s = 1024;
        int i = 5000;
        float f = 5.67f;
        double d = 9.99;

        // Individual expression results:
        // (f * b) -> float * byte  = float  (5.67f * 42 = 238.14)
        // (i / c) -> int / char    = int    (5000 / 97 = 51)
        // (d - s) -> double - short = double (9.99 - 1024 = -1014.01)
        System.out.println((f * b) + " " + (i / c) + " " + (d - s));
        // float + int + double = double --> as double is the largest data type

        double result = ((f * b) + (i / c) - (d - s)); // Implicit casting: although all variables are of different types, the result is a double
        System.out.println("Result: " + result);

        // --------------------------------------------------------------------
        // 4. NARROWING OVERFLOW EXAMPLE (COUNTERPART EXAMPLE)
        // --------------------------------------------------------------------
        // byte holds -128 to 127 (256 values). Casting 257 wraps around via modulo 256.
        System.out.println("\n--- 4. Narrowing Overflow Check ---");
        int largeInt = 257;
        byte wrappedByte = (byte) largeInt; // 257 % 256 = 1
        System.out.println("Casting int 257 to byte: " + wrappedByte);
    }
}

/*
 * ============================================================================
 * PERSONAL TYPE CASTING NOTES (PRESERVED):
 * ============================================================================
 * Type Casting:
 *      Type casting is the process of converting a variable from one data type
 *      to another. There are two types of type casting in Java:
 *
 *      1. Implicit Casting (Widening):
 *         Automatically converting a smaller data type to a larger data type.
 *         Ex: int to double, float to double, byte to int, short to int.
 *
 *      2. Explicit Casting (Narrowing):
 *         Manually converting a larger data type to a smaller data type.
 *         Ex: double to int, double to float, int to byte, int to short.
 *
 * Smaller data type:
 *      A data type that has a smaller range or size compared to another data type.
 *
 * Larger data type:
 *      A data type that has a larger range or size compared to another data type.
 * ============================================================================
 */

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Automatic Promotion of byte/short/char to int:
 *    In Java, arithmetic operations on byte, short, or char ALWAYS promote the
 *    operands to 'int' first. For example:
 *        byte a = 50;
 *        // byte b = a * 2;        // COMPILATION ERROR: result of (a * 2) is an int!
 *        byte b = (byte) (a * 2);  // Fix: Explicitly cast the expression back to byte.
 *
 * 2. Integer Division Before Widening:
 *    In your expression (i / c), both 'i' (5000) and 'c' ('a' = 97) are whole
 *    numbers, so Java performs integer division (51, dropping .546...) BEFORE
 *    promoting the final sum to double.
 *
 * 3. Precision Loss & Wrap-Around Overflow:
 *    Narrowing a double to an int truncates decimals without rounding, and
 *    narrowing an out-of-range number into byte/short silently wraps around
 *    using two's complement arithmetic.
 * ============================================================================
 */