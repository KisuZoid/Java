package Java.JAVA_DSA;

/**
 * ============================================================================
 * LOOPING STATEMENTS & LOOP CONTROL IN JAVA
 * ============================================================================
 * 1. for loop: Entry-controlled loop ideal when the exact number of iterations
 *    is known beforehand (initialization -> condition -> body -> update).
 * 2. while loop: Entry-controlled loop ideal when the number of iterations is
 *    unknown and depends on a dynamic condition remaining true.
 * 3. do-while loop: Exit-controlled loop that executes the body first and
 *    checks the condition afterward, guaranteeing at least one execution.
 * 4. Enhanced for-each loop: Cleanly iterates over arrays and collections
 *    without manual index tracking.
 * 5. Loop Control (break / continue): 'break' exits the loop immediately;
 *    'continue' skips the remaining statements in the current iteration.
 * ============================================================================
 */
public class _006_Loops {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. FOR LOOP (ENTRY-CONTROLLED)
        // --------------------------------------------------------------------
        // Syntax: for (initialization; condition; update) { // perform code }
        System.out.println("--- 1. For Loop Output ---");
        for (int i = 0; i < 5; i++) {
            System.out.println("Iteration " + i);
        }

        // --------------------------------------------------------------------
        // 2. WHILE LOOP (ENTRY-CONTROLLED)
        // --------------------------------------------------------------------
        // Syntax: while (condition == true) { // perform code }
        System.out.println("\n--- 2. While Loop Output ---");
        int j = 0;
        while (j < 5) {
            System.out.println("Iteration " + j);
            j++;
        }

        // --------------------------------------------------------------------
        // 3. DO-WHILE LOOP (EXIT-CONTROLLED)
        // --------------------------------------------------------------------
        // Syntax: do { // perform code } while (condition == true);
        // Gives at least one iteration even if the condition is initially false.
        System.out.println("\n--- 3. Do-While Loop Output ---");
        int k = 0;
        do {
            System.out.println("Iteration " + k);
            k++;
        } while (k < 5);

        // --------------------------------------------------------------------
        // 4. ENHANCED FOR-EACH & BREAK / CONTINUE (COUNTERPART EXAMPLES)
        // --------------------------------------------------------------------
        System.out.println("\n--- 4. Enhanced For-Each & Control Output ---");
        int[] numbers = {10, 20, 30, 40, 50};
        for (int num : numbers) {
            if (num == 20) {
                continue; // Skips 20 and moves to the next iteration
            }
            if (num == 40) {
                break;    // Exits the loop completely when 40 is reached
            }
            System.out.println("Value: " + num);
        }
    }
}

/*
 * ============================================================================
 * PERSONAL LOOPING NOTES (PRESERVED):
 * ============================================================================
 * Looping Statements in Java:
 *
 * 1. for loop: Used to execute a block of code a specific number of times.
 * 2. while loop: Used to execute a block of code as long as a condition is true.
 * 3. do-while loop: Similar to the while loop, but guarantees at least one execution.
 * ============================================================================
 */

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Infinite Loops:
 *    Forgetting the update step (e.g., omitting 'j++;' inside a while loop) or
 *    writing a condition that is always true causes the loop to run forever.
 *
 * 2. Off-By-One Errors (< vs. <=):
 *    Starting at index 0 and using '<= length' (instead of '< length') will
 *    execute one extra iteration and throw an ArrayIndexOutOfBoundsException.
 *
 * 3. Semicolon After Loop Header:
 *    Writing 'for (int i = 0; i < 5; i++);' or 'while (j < 5);' creates an empty
 *    loop body—the loop runs silently and the block below only executes once
 *    (or hangs forever in a while loop).
 *
 * 4. Missing Semicolon in do-while:
 *    Unlike 'for' and 'while', a 'do { ... } while (condition);' statement MUST
 *    end with a semicolon after the closing parenthesis.
 * ============================================================================
 */