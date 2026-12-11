package Java.JAVA_DSA;

/**
 * ============================================================================
 * RECURSION FUNDAMENTALS: CALL STACK, BASE CONDITION, RECURRENCE & BINARY SEARCH
 * ============================================================================
 * 1. Recursion: A function calling itself to break a complex problem down into
 *    smaller, identical subproblems until reaching a known Base Condition.
 * 2. Call Stack & Space Complexity: Every active recursive call stays on the
 *    Stack until it finishes and returns to its caller. Thus, recursive space
 *    complexity is proportional to the maximum recursion tree depth (O(N) for
 *    fibo, O(log N) for recursive Binary Search)—never O(1).
 * 3. Three Pillars of Designing Any Recursive Function:
 *    - Arguments  : State passed down into future recursive calls (e.g., s, e).
 *    - Return Type: What each subproblem hands back to its parent caller.
 *    - Body       : Local variables computed only for the current call (e.g., mid).
 * 4. Types of Recurrence Relations:
 *    - Linear Recurrence           : F(N) = F(N - 1) + F(N - 2) (e.g., Fibonacci)
 *    - Divide & Conquer Recurrence : F(N) = O(1) + F(N / 2)     (e.g., Binary Search)
 * ============================================================================
 */
public class _035_Recurssion {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. TAIL RECURSION EXAMPLE (PRINTING 5 TIMES)
        // --------------------------------------------------------------------
        System.out.println("--- 1. Tail Recursion Output ---");
        print(1);

        // --------------------------------------------------------------------
        // 2. LINEAR RECURRENCE RELATION: NTH FIBONACCI NUMBER
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Recursive Fibonacci Output ---");
        System.out.println("fibo(6) = " + fibo(6));

        // --------------------------------------------------------------------
        // 3. DIVIDE & CONQUER RECURRENCE: RECURSIVE BINARY SEARCH
        // --------------------------------------------------------------------
        System.out.println("\n--- 3. Recursive Binary Search Output ---");
        int[] arr = {1, 2, 3, 4, 5, 6};
        System.out.println("Index of 4 in {1, 2, 3, 4, 5, 6}: " + search(arr, 4, 0, arr.length - 1));

        // --------------------------------------------------------------------
        // 4. HEAD VS. TAIL RECURSION (COUNTERPART EXAMPLE)
        // --------------------------------------------------------------------
        // Shows how printing BEFORE vs. AFTER the recursive call reverses output
        // as calls unwind from the Call Stack!
        System.out.println("\n--- 4. Unwinding Call Stack (Head Recursion) Output ---");
        printUnwinding(1);
        System.out.println();
    }

    // ------------------------------------------------------------------------
    // A. TAIL RECURSION (RECURSIVE CALL IS THE VERY LAST STATEMENT)
    // ------------------------------------------------------------------------
    static void print(int n) {
        if (n == 5) { // Base condition
            System.out.println("Hello World");
            return;
        }
        System.out.println("Hello World");

        // This is tail recursion:
        // This is the last function call in the method body.
        print(n + 1);
    }

    // ------------------------------------------------------------------------
    // B. LINEAR RECURRENCE: FIBONACCI -> O(2^N) TIME, O(N) STACK SPACE
    // ------------------------------------------------------------------------
    static int fibo(int n) {
        if (n < 2) { // Base condition: fibo(0) = 0, fibo(1) = 1
            return n;
        }
        return fibo(n - 1) + fibo(n - 2); // fibo(n) = fibo(n-1) + fibo(n-2) -> recurrence relation
    }

    // ------------------------------------------------------------------------
    // C. DIVIDE & CONQUER RECURRENCE: BINARY SEARCH -> O(log N) TIME & SPACE
    // ------------------------------------------------------------------------
    // s, e -> passed into future function calls => arguments
    // m    -> used only in current function call, not pushed to future calls => body of function
    // Whenever calling a recursive function with a non-void return type, make sure to RETURN its result!
    static int search(int[] arr, int target, int s, int e) {
        if (s > e) {
            return -1;
        }

        int m = s + (e - s) / 2;

        if (arr[m] == target) {
            return m;
        } else if (target < arr[m]) {
            return search(arr, target, s, m - 1);
        } else {
            return search(arr, target, m + 1, e);
        }
    }

    // ------------------------------------------------------------------------
    // D. COUNTERPART EXAMPLE: PRINTING WHILE STACK UNWINDS (5 -> 4 -> 3 -> 2 -> 1)
    // ------------------------------------------------------------------------
    static void printUnwinding(int n) {
        if (n > 5) {
            return;
        }
        printUnwinding(n + 1); // Pushes all calls onto Stack first
        System.out.print(n + " "); // Executes only AFTER child call finishes & pops!
    }
}

/*
 * ============================================================================
 * PERSONAL RECURSION, CALL STACK & RECURRENCE NOTES (PRESERVED):
 * ============================================================================
 * Note:
 *     1. While a function has not finished executing, it remains in the Stack.
 *     2. When a function finishes executing, it is removed from the Stack, and
 *        the flow of the program is restored to where the function was called.
 *
 * Base Condition:
 *     It is the condition where our recursion stops making new calls.
 *
 *     If no base condition -> function will keep on calling => Stack will be
 *     filled again and again (each time takes some memory) -> memory will
 *     exceed the limit => StackOverflowError.
 *
 * Recursion:
 *     Function calling itself.
 *
 * Why Recursion:
 *     - It helps us solve bigger, complex problems in a simple way.
 *     - We can convert a recursive solution into iteration and vice-versa.
 *     - Space complexity is NOT constant because of recursive call stack frames.
 *     - Helps us break down bigger problems into smaller ones.
 *
 * Visualize recursion:
 *     Program start:
 *     |
 *     main()
 *     |
 *     print(1)
 *     |
 *     print(2)
 *     |
 *     print(3)
 *     |
 *     print(4)
 *     |
 *     print(5) -> print(4) -> print(3) -> print(2) -> print(1) -> main() -> program finished
 *
 *     -> Break bigger problem into smaller ones.
 *     -> The base condition is represented by the answers we already have;
 *        in the case of Fibonacci numbers, f(0) = 0, f(1) = 1.
 *
 * How to understand and approach a problem:
 *     1. Identify if the problem can be broken down into smaller ones or not.
 *     2. Write a recurrence relation if needed.
 *     3. Draw the recursive tree.
 *     4. About the tree:
 *        - See the flow of functions, how they are getting pushed onto the Stack.
 *        - Identify & focus on left tree calls and right tree calls.
 *        - Draw the tree and pointers again and again using pen and paper, and
 *          use a debugger to observe the flow.
 *     5. See how the values and what type of values are returning at each step;
 *        see where the function call comes out. In the end, you come out of main().
 *
 * Variables (VVV. Important):
 *     -> Arguments   -> Will go into the next function call.
 *     -> Return Type -> Value passed back to the caller.
 *     -> Body        -> Variables specific to that single call go inside the body.
 *
 * Binary Search with recursion:
 *     -> Compare -> O(1)
 *     -> Dividing into 2 halves
 *     F(N) => O(1) + F(N/2) -> recurrence relation
 *
 * Types of recurrence relation:
 *     1. Linear Recurrence relation -> ex: fibo
 *     2. Divide and Conquer recurrence relation -> ex: BS => search space is divided
 * ============================================================================
 */

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Forgetting 'return' Before Recursive Calls in Non-Void Functions:
 *    In search(), writing 'search(arr, target, s, m - 1);' without 'return'
 *    causes a compilation error ("missing return statement") because the deeper
 *    call's answer would be discarded instead of passed back up the Stack!
 *
 * 2. Base Condition Must Catch Edge Inputs (e.g., n < 2 vs. n == 0 || n == 1):
 *    Writing 'if (n < 2) return n;' (or 'if (n <= 0) return 0;') protects against
 *    negative inputs, whereas 'if (n == 5)' in print(n) will cause infinite
 *    recursion (StackOverflowError) if called with print(6).
 *
 * 3. Plain Recursive Fibonacci Is O(2^N) Exponential Time:
 *    fibo(n - 1) + fibo(n - 2) recalculates the exact same subtrees thousands
 *    of times (e.g., fibo(3) is recomputed 3 times inside fibo(6)). For large N
 *    (N > 40), optimize with Memoization (Dynamic Programming) or Iteration.
 * ============================================================================
 */