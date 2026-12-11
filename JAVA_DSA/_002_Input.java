package Java.JAVA_DSA;

import java.util.Scanner; // Scanner class is present in java.util package, used to take primitive types & String input from the user.

/**
 * ============================================================================
 * USER INPUT IN JAVA USING THE SCANNER CLASS
 * ============================================================================
 * 1. Scanner (java.util.Scanner): Utility class used to parse primitive types
 *                                 (int, double, boolean) and Strings from an
 *                                 input stream like System.in.
 * 2. System.in: Standard input stream connected to the keyboard/console.
 * 3. next() vs. nextLine(): next() reads a single word up to whitespace, while
 *                           nextLine() reads the entire line until Enter (\n).
 * 4. input.close(): Closes the Scanner and releases underlying stream resources.
 * ============================================================================
 */
public class _002_Input {

    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. INITIALIZING SCANNER & READING FULL LINE INPUT
        // --------------------------------------------------------------------
        Scanner input = new Scanner(System.in); // Create a Scanner object

        System.out.println("--- 1. String Input (nextLine) ---");
        System.out.print("Enter your name: "); // Prompt the user for input
        String name = input.nextLine(); // Read a line of text from the user
        System.out.println("Hello, " + name + "!"); // Greet the user

        // --------------------------------------------------------------------
        // 2. READING PRIMITIVES & SINGLE WORDS (COUNTERPART EXAMPLE)
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Primitive & Single-Token Input ---");
        System.out.print("Enter your age (int): ");
        int age = input.nextInt(); // Reads an integer value

        System.out.print("Enter your city (single word): ");
        String city = input.next(); // Reads next token (stops at space)

        System.out.println("Age: " + age + ", City: " + city);

        // --------------------------------------------------------------------
        // 3. CLOSING THE SCANNER
        // --------------------------------------------------------------------
        input.close(); // Close the scanner
    }
}

/*
 * ============================================================================
 * PERSONAL KEYWORD & METHOD NOTES (PRESERVED):
 * ============================================================================
 * System.out:
 *      It is a standard output stream in Java, used to print output to the console.
 *
 * Scanner:
 *      It is a class in Java that is used to take input from the user.
 *
 * nextLine():
 *      It is a method of the Scanner class that reads a line of text from the user,
 *      i.e., it captures the entire line of input until the user presses Enter.
 *
 * System.in:
 *      It is an input stream in Java, used to read input from the user.
 *
 * new:
 *      It is a keyword in Java that is used to create new objects.
 *
 * close():
 *      It is a method of the Scanner class that closes the scanner object and
 *      releases any associated resources.
 *
 * nextInt():
 *      It is a method of the Scanner class that reads an integer value from the user.
 *
 * next():
 *      It is a method of the Scanner class that reads the next token (word) from
 *      the user.
 * ============================================================================
 */

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. The nextInt() -> nextLine() Buffer Trap:
 *    nextInt() (and next(), nextDouble(), etc.) reads only the value and leaves
 *    the trailing newline ('\n') in the input buffer. If you call nextLine()
 *    right after nextInt(), it will immediately consume that leftover '\n' and
 *    return an empty string. Fix: Add an extra 'input.nextLine();' to clear it.
 *
 * 2. Closing System.in:
 *    Calling input.close() also closes the underlying System.in stream. Do not
 *    create a new Scanner(System.in) later in the same program after closing it,
 *    or it will throw a NoSuchElementException.
 *
 * 3. InputMismatchException:
 *    Entering text (like "abc") when nextInt() expects a number will crash the
 *    program at runtime with InputMismatchException.
 * ============================================================================
 */