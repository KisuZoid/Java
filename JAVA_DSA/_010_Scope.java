package Java.JAVA_DSA;

/**
 * ============================================================================
 * VARIABLE SCOPE IN JAVA: CLASS, METHOD, BLOCK & LOOP SCOPE
 * ============================================================================
 * 1. Scope: The region of a program where a declared variable is visible and
 *    accessible. Once execution exits that region, local/block/loop variables
 *    are popped from Stack memory.
 * 2. Class Scope (Static / Instance Fields): Declared inside a class outside any
 *    method or block; accessible across all methods in the class.
 * 3. Method Scope (Local Variables & Parameters): Declared inside a method;
 *    exists only during that method's execution on the Stack.
 * 4. Block Scope ({ ... }): Declared inside curly braces (if, switch, or bare
 *    blocks); cannot be accessed outside the closing brace '}'.
 * 5. Loop Scope: Loop counter and variables declared inside a loop exist only
 *    for the lifetime of that loop.
 * ============================================================================
 */
public class _010_Scope {

    // ------------------------------------------------------------------------
    // A. CLASS SCOPE (COUNTERPART EXAMPLE MATCHING YOUR NOTES)
    // ------------------------------------------------------------------------
    static int classVar = 100; // Accessible in main() and all static methods of this class

    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. METHOD SCOPE & BLOCK SCOPE
        // --------------------------------------------------------------------
        System.out.println("--- 1. Method & Block Scope Output ---");
        int a = 10; // Method scope: accessible anywhere inside main()
        int b = 20;

        {
            a = 30; // 'a' is modified, as 'a' is defined in bigger scope outside the block, so no need to define again.
            System.out.println(a); // 30

            int c = 50; // Values initialized in block will remain in block and can't be used outside the block.
            System.out.println(c); // 50
        }

        // 'c' is not defined outside the block; scope of 'c' is only within the block.
        // System.out.println(c); -> gives error: cannot find symbol

        // Since 'c' went out of scope above, you CAN re-declare a brand new 'c' outside:
        int c = 99;
        System.out.println("New 'c' declared outside block: " + c); // 99

        System.out.println(a); // 30
        System.out.println(b); // 20

        // --------------------------------------------------------------------
        // 2. LOOP SCOPE (COUNTERPART EXAMPLE)
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Loop Scope Output ---");
        for (int i = 0; i < 3; i++) {
            int loopTemp = i * 10; // Loop scope: recreated on each iteration, destroyed after loop ends
            System.out.println("i = " + i + ", loopTemp = " + loopTemp);
        }
        // System.out.println(i);        -> gives error: 'i' is only accessible inside the for loop
        // System.out.println(loopTemp); -> gives error: 'loopTemp' is only accessible inside the for loop

        // --------------------------------------------------------------------
        // 3. CLASS & METHOD SCOPE VERIFICATION (COUNTERPART EXAMPLE)
        // --------------------------------------------------------------------
        System.out.println("\n--- 3. Class & Method Scope Output ---");
        System.out.println("Class variable inside main(): " + classVar);
        demoMethodScope(77);
    }

    // ------------------------------------------------------------------------
    // B. HELPER METHOD DEMONSTRATING METHOD & CLASS SCOPE
    // ------------------------------------------------------------------------
    static void demoMethodScope(int paramVar) {
        int methodLocal = 42; // Method scope: 'a' and 'b' from main() are NOT accessible here
        System.out.println("Inside demoMethodScope -> classVar: " + classVar
                + ", paramVar: " + paramVar + ", methodLocal: " + methodLocal);
    }
}

/*
 * ============================================================================
 * PERSONAL VARIABLE SCOPE NOTES (PRESERVED):
 * ============================================================================
 * Scope:
 * The area of the program where a variable is accessible. In Java, there are
 * four types of scope: class scope, method scope, block scope, and loop scope.
 *
 * 1. Class scope:
 *    Variables declared within a class but outside of any method, constructor, or
 *    block. These variables are called class variables (static) or instance
 *    variables and can be accessed by all methods in the class.
 *
 * 2. Method scope:
 *    Variables declared within a method. These variables are called local variables
 *    and can only be accessed within the method where they are declared.
 *
 * 3. Block scope:
 *    Variables declared within a block of code, such as an if statement or a
 *    standalone { } block. These variables can only be accessed within the block
 *    where they are declared.
 *
 * 4. Loop scope:
 *    Variables declared within a loop. These variables can only be accessed within
 *    the loop where they are declared.
 * ============================================================================
 */

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Cannot Re-Declare an Outer Local Variable Inside an Inner Block:
 *    Unlike JavaScript or C++, Java does NOT allow declaring a new local variable
 *    with the exact same name as an enclosing method/block variable:
 *        int a = 10;
 *        {
 *            // int a = 30; // COMPILATION ERROR: variable 'a' is already defined in method main
 *            a = 30;        // Valid: modifies the existing 'a' from the outer scope
 *        }
 *    (Note: Shadowing IS allowed only when a local variable shares a name with a
 *    CLASS-level field, e.g., 'int classVar = 5;' inside a method.)
 *
 * 2. Local Variables Have No Default Values:
 *    Class-scope variables automatically get default values (0, false, null),
 *    whereas method/block/loop variables MUST be explicitly initialized before
 *    reading them, or the compiler throws "variable might not have been initialized".
 * ============================================================================
 */