package Java.JAVA_DSA;

import java.util.ArrayList;

/**
 * ============================================================================
 * PRETTY PRINTING (printf / String.format) & THE '+' OPERATOR IN JAVA
 * ============================================================================
 * 1. System.out.printf(format, args...): Formats output using placeholders
 *    (e.g., %.2f rounds a floating-point value to 2 decimal places). Prefer '%n'
 *    over '\n' for platform-independent line breaks.
 * 2. String.format(format, args...) (Counterpart): Uses the exact same format
 *    specifiers as printf(), but returns a formatted String instead of printing.
 * 3. Operator Overloading of '+' in Java:
 *    - Java does NOT support user-defined operator overloading, EXCEPT '+' is
 *      built-in overloaded for numeric addition AND String concatenation.
 *    - Rule: '+' works ONLY on primitives OR with complex objects IF AND ONLY IF
 *      at least one operand is of type 'String' (converting non-Strings via
 *      String.valueOf() -> obj.toString()).
 * 4. char Arithmetic vs. String Concatenation:
 *    - 'a' + 'b' adds their integer ASCII/Unicode values (97 + 98 = 195).
 *    - "a" + "b" concatenates two Strings ("ab").
 * ============================================================================
 */
public class _030_PrettyPrinting {
    @SuppressWarnings("removal")
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. FORMATTED PRINTING WITH System.out.printf() & PLACEHOLDERS
        // --------------------------------------------------------------------
        System.out.println("--- 1. printf() Format Specifiers Output ---");
        float a = 453.1234f;
        System.out.printf("Formatted number is %.2f %n", a); // Also rounds off to 2 decimal values
        // % -> is placeholder
        /*
            %s (String): Outputs a string. If the argument is not a string, it automatically calls toString().
            %d (Decimal Integer): Formats standard integers (e.g., int, long, short, byte).
            %f (Floating-point): Formats decimal numbers (e.g., float, double).
            %b (Boolean): Outputs "true" or "false" based on boolean expressions.
            %c (Character): Formats a single Unicode character.
            %h (Hash Code): Outputs the hex representation of the object's hash code.
            %n (Line Separator): Inserts a platform-specific newline character (preferable over \n).
        */
        // .2 --> controls how many decimal digits are displayed

        System.out.printf("Pie: %.3f %n", Math.PI);

        System.out.printf("Hello, I am %s and I am %s %n%n", "Kislay", "Cool");

        // --------------------------------------------------------------------
        // 2. '+' OPERATOR: CHAR ASCII MATH VS. STRING CONCATENATION
        // --------------------------------------------------------------------
        System.out.println("--- 2. '+' Operator Rules Output ---");
        System.out.println('a' + 'b');            // 195 --> sum of ASCII values of 'a' (97) and 'b' (98)
        System.out.println("a" + "b");            // ab  --> String will not be converted into ASCII value
        System.out.println((char) ('a' + 3));     // d   --> 97 + 3 = 100, cast back to char 'd'

        System.out.println("a" + 1);              // a1
        // Integer primitive '1' is autoboxed to Integer (wrapper class) which calls toString()
        // => same as after a few steps: "a" + "1"

        // String + nonString ==> converts nonString into String via toString() method
        System.out.println("Kislay" + new ArrayList<>());
        System.out.println("Kislay" + new Integer(56));

        // System.out.println(new Integer(56) + new ArrayList<>()); --> Compilation Error!
        System.out.println(new Integer(56) + "" + new ArrayList<>());
        // '+' operator can only be used with primitive data types OR with complex objects
        // provided AT LEAST ONE of those operands is of type String.

        // If at least one operand is String => result will be of type String
        System.out.println("a" + 'a'); // aa

        // --------------------------------------------------------------------
        // 3. String.format() & WIDTH PADDING (COUNTERPART EXAMPLE)
        // --------------------------------------------------------------------
        System.out.println("\n--- 3. String.format() & Column Padding Output ---");
        String formattedCard = String.format("Name: %-10s | Score: %05d | Avg: %.1f", "Kislay", 85, 92.67);
        System.out.println(formattedCard);
    }
}

/*
 * ============================================================================
 * PERSONAL PrintStream.printf() DOCUMENTATION NOTES (PRESERVED):
 * ============================================================================
 * PrintStream java.io.PrintStream.printf(String format, Object... args)
 * A convenience method to write a formatted string to this output stream using
 * the specified format string and arguments.
 *
 * An invocation of this method of the form out.printf(format, args) behaves in
 * exactly the same way as the invocation:
 *
 *     out.format(format, args)
 * ============================================================================
 */

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Format Specifier Mismatch Throws IllegalFormatConversionException:
 *    Passing a String to '%d' or an integer to '%.2f' (e.g., System.out.printf("%.2f", 10))
 *    compiles without warning, but crashes at runtime with
 *    java.util.IllegalFormatConversionException! Always match '%d' to whole
 *    numbers and '%f' to float/double.
 *
 * 2. Left-to-Right Evaluation Order with '+':
 *    Because '+' evaluates from left to right:
 *      - System.out.println("Sum: " + 10 + 20); -> "Sum: 1020" (String + 10 = "Sum: 10", then + 20 = "Sum: 1020")
 *      - System.out.println(10 + 20 + " is Sum"); -> "30 is Sum" (10 + 20 = 30 first, then + " is Sum")
 *    Wrap arithmetic in parentheses ("Sum: " + (10 + 20)) when mixing with Strings.
 *
 * 3. 'new Integer(56)' Is Deprecated Since Java 9:
 *    Prefer 'Integer.valueOf(56)' or autoboxing ('Integer x = 56;') in modern Java.
 * ============================================================================
 */