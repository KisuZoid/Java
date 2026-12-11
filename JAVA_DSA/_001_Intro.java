package Java.JAVA_DSA; // Package Declaration --> indicates the folder structure where this Java file is located

/**
 * ============================================================================
 * JAVA PROGRAM STRUCTURE, COMMENTS & THE MAIN METHOD
 * ============================================================================
 * 1. package: Declares the folder/namespace hierarchy where this file lives.
 * 2. class: A named blueprint grouping properties (variables) and functions
 *           (methods). A 'public' class name must match the filename.
 * 3. public static void main(String[] args): The standard entry point where
 *    the JVM starts executing a Java application.
 * 4. System.out.println(): Prints text to the standard output console followed
 *                          by a new line.
 * ============================================================================
 */
public class _001_Intro { // class _001_Intro is public, i.e., accessible from other classes

    public static void main(String[] args) { // main method: entry point of the program

        // --------------------------------------------------------------------
        // 1. CONSOLE OUTPUT
        // --------------------------------------------------------------------
        System.out.println("--- 1. Console Output ---");
        System.out.println("Hello World"); // Prints "Hello World" to the console

        // --------------------------------------------------------------------
        // 2. COMMAND-LINE ARGUMENTS (COUNTERPART EXAMPLE)
        // --------------------------------------------------------------------
        // Demonstrates how String[] args works when arguments are passed at runtime
        System.out.println("\n--- 2. Command-Line Arguments Check ---");
        System.out.println("Arguments passed: " + args.length);
        if (args.length > 0) {
            System.out.println("First argument: " + args[0]);
        }
    }
}

// Single-line comment

/*
 * Multi-line
 * comment
 */

/**
 * Javadoc comment (used for generating documentation and class/method headers)
 */

/*
 * ============================================================================
 * PERSONAL KEYWORD & SYNTAX NOTES (PRESERVED):
 * ============================================================================
 * class:
 *      It is the name and group of properties and functions.
 *
 * public:
 *      It is the access modifier that allows the class/method to be accessible
 *      from other classes (including the JVM).
 *
 * static:
 *      It allows the main method/function to be called without creating an
 *      instance/object of the class _001_Intro.
 *
 * void:
 *      It indicates that the main method does not return any value.
 *
 * main:
 *      It is the name of the method that is the entry point of the program.
 *
 * String[] args:
 *      It is an array of Strings that can be passed as command-line arguments.
 *
 * main(String[] args):
 *      It means that the main method takes an array of Strings as input. In
 *      simple words, it allows the program to accept input from the user at runtime.
 * ============================================================================
 */