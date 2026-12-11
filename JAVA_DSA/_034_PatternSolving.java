package Java.JAVA_DSA;

/**
 * ============================================================================
 * PATTERN PRINTING IN JAVA: NESTED LOOPS, SYMMETRY & BOUNDARY DISTANCE MATH
 * ============================================================================
 * 1. Core 3-Step Pattern Framework:
 * - Step 1 (Outer Loop -> Rows): Count total lines to print ('row' from 1..N
 * or 1..2N - 1 for vertically symmetric patterns).
 * - Step 2 (Inner Loops -> Spaces & Columns): Derive the formula connecting
 * 'row' to 'noOfSpaces' and 'totalColInRow'.
 * - Step 3 (What to Print): Print '*', 'col', 'row', or a distance-from-edge
 * formula, followed by 'System.out.println()' at the end of every row.
 * 2. Patterns Covered in This File:
 * - pattern1 : Solid N x N Square
 * - pattern2 : Left-Aligned Right Triangle
 * - pattern3 : Inverted Left-Aligned Right Triangle ('n - row + 1')
 * - pattern4 : Number Right Triangle (1 .. row)
 * - pattern5 : Horizontal Arrow / Half-Diamond ('row > n ? 2n - row : row')
 * - pattern6 : Right-Aligned Triangle (leading spaces + stars)
 * - pattern28 : Full Diamond Star Pattern (centered spaces + '* ')
 * - pattern30 : Number Palindrome Pyramid (descending 'row..1' + ascending
 * '2..row')
 * - pattern31 : Concentric Number Square (min distance to all 4 walls)
 * 3. Time & Space Complexity: Every N-row pattern runs in O(N^2) time and O(1)
 * space.
 * ============================================================================
 */
public class _034_PatternSolving {
    public static void main(String[] args) {

        System.out.println("--- Pattern 1: Solid Square (n = 5) ---");
        pattern1(5);
        System.out.println();

        System.out.println("--- Pattern 2: Right Triangle (n = 5) ---");
        pattern2(5);
        System.out.println();

        System.out.println("--- Pattern 3: Inverted Right Triangle (n = 5) ---");
        pattern3(5);
        System.out.println();

        System.out.println("--- Pattern 4: Number Triangle (n = 5) ---");
        pattern4(5);
        System.out.println();

        System.out.println("--- Pattern 5: Half-Diamond / Arrow (n = 5) ---");
        pattern5(5);
        System.out.println();

        System.out.println("--- Pattern 6: Right-Aligned Triangle (n = 5) ---");
        pattern6(5);
        System.out.println();

        System.out.println("--- Pattern 28: Full Diamond (n = 5) ---");
        pattern28(5);
        System.out.println();

        System.out.println("--- Pattern 30: Number Palindrome Pyramid (n = 5) ---");
        pattern30(5);
        System.out.println();

        System.out.println("--- Pattern 31: Concentric Number Square (n = 4) ---");
        pattern31(4);
        System.out.println();

        System.out.println("--- Counterpart Pattern: Hollow Square Border (n = 5) ---");
        patternHollowSquare(5);
        System.out.println();
    }

    // ------------------------------------------------------------------------
    // A. PATTERN 1: SOLID N x N SQUARE
    // ------------------------------------------------------------------------
    static void pattern1(int n) {
        for (int row = 1; row <= n; row++) {
            // For every row, run the col
            for (int col = 1; col <= n; col++) {
                System.out.print("* ");
            }
            // When one row is printed, we need to add a newline
            System.out.println();
        }
    }

    // ------------------------------------------------------------------------
    // B. PATTERN 2: RIGHT-ANGLED TRIANGLE (col <= row)
    // ------------------------------------------------------------------------
    static void pattern2(int n) {
        for (int row = 1; row <= n; row++) {
            // For every row, run the col
            for (int col = 1; col <= row; col++) {
                System.out.print("* ");
            }
            // When one row is printed, we need to add a newline
            System.out.println();
        }
    }

    // ------------------------------------------------------------------------
    // C. PATTERN 3: INVERTED RIGHT-ANGLED TRIANGLE (col <= n - row + 1)
    // ------------------------------------------------------------------------
    static void pattern3(int n) {
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= n - row + 1; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    // ------------------------------------------------------------------------
    // D. PATTERN 4: NUMBER TRIANGLE (1 TO ROW)
    // ------------------------------------------------------------------------
    static void pattern4(int n) {
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print(col + " ");
            }
            System.out.println();
        }
    }

    // ------------------------------------------------------------------------
    // E. PATTERN 5: HALF-DIAMOND / ARROW (2N - 1 ROWS)
    // ------------------------------------------------------------------------
    static void pattern5(int n) {
        for (int row = 1; row <= n * 2 - 1; row++) {
            int totalColInRow = row > n ? n * 2 - row : row;

            for (int col = 1; col <= totalColInRow; col++) {
                System.out.print("* ");
            }
            System.out.println();

            // Alternative split if-else draft (Preserved):
            // if (row <= n) {
            // for (int col = 1; col <= row; col++) {
            // System.out.print("* ");
            // }
            // System.out.println();
            // } else {
            // for (int col = 1; col <= n * 2 - row; col++) {
            // System.out.print("* ");
            // }
            // System.out.println();
            // }
        }
    }

    // ------------------------------------------------------------------------
    // F. PATTERN 6: RIGHT-ALIGNED TRIANGLE (SPACES + STARS)
    // ------------------------------------------------------------------------
    static void pattern6(int n) {
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= n - row; col++) {
                System.out.print("  "); // Double space matches width of "* "
            }
            for (int col = 1; col <= row; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    // ------------------------------------------------------------------------
    // G. PATTERN 28: FULL DIAMOND PATTERN (SYMMETRIC SPACES + '* ')
    // ------------------------------------------------------------------------
    static void pattern28(int n) {
        for (int row = 1; row <= n * 2 - 1; row++) {
            int totalColInRow = row > n ? n * 2 - row : row;
            int noOfSpaces = n - totalColInRow;

            for (int s = 0; s < noOfSpaces; s++) {
                System.out.print(" "); // Single space centers "* " into an equilateral diamond
            }

            for (int col = 1; col <= totalColInRow; col++) {
                System.out.print("* ");
            }
            System.out.println();

            // Alternative split if-else draft (Preserved):
            // if (row <= n) {
            // for (int col = 1; col <= n - row; col++) {
            // System.out.print(" ");
            // }
            // for (int col = 1; col <= row; col++) {
            // System.out.print("* ");
            // }
            // System.out.println();
            // } else {
            // for (int col = 1; col <= row - n; col++) {
            // System.out.print(" ");
            // }
            // for (int col = 1; col <= n * 2 - row; col++) {
            // System.out.print("* ");
            // }
            // System.out.println();
            // }
        }
    }

    // ------------------------------------------------------------------------
    // H. PATTERN 30: PALINDROMIC NUMBER PYRAMID
    // ------------------------------------------------------------------------
    static void pattern30(int n) {
        for (int row = 1; row <= n; row++) {
            int noOfSpaces = n - row;
            for (int s = 1; s <= noOfSpaces; s++) {
                System.out.print("  ");
            }

            // Left descending half: row down to 1
            for (int col = row; col >= 1; col--) {
                System.out.print(col + " ");
            }
            // Right ascending half: 2 up to row
            for (int col = 2; col <= row; col++) {
                System.out.print(col + " ");
            }
            System.out.println();

            // Alternative single-loop ternary draft (Preserved):
            // int totalColInRow = row * 2 - 1;
            // for (int col = 1; col <= totalColInRow; col++) {
            // int print = col <= totalColInRow / 2 + 1 ? row + 1 - col : col + 1 - row;
            // System.out.print(print + " ");
            // }
            // System.out.println();
        }
    }

    // ------------------------------------------------------------------------
    // I. PATTERN 31: CONCENTRIC NUMBER SQUARE (WALL DISTANCE FORMULA)
    // ------------------------------------------------------------------------
    static void pattern31(int n) {
        int originalN = n;
        n = n * 2 - 2; // Grid indices run 0 .. (2*originalN - 2)
        for (int row = 0; row <= n; row++) {
            for (int col = 0; col <= n; col++) {
                // Minimum distance to Top (row), Left (col), Bottom (n - row), Right (n - col)
                int atEveryIndex = originalN - Math.min(Math.min(row, col), Math.min(n - row, n - col));
                System.out.print(atEveryIndex + " ");
            }
            System.out.println();
        }
    }

    // ------------------------------------------------------------------------
    // J. COUNTERPART PATTERN: HOLLOW SQUARE BORDER (BOUNDARY CONDITION)
    // ------------------------------------------------------------------------
    static void patternHollowSquare(int n) {
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= n; col++) {
                if (row == 1 || row == n || col == 1 || col == n) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
/*
 * •
 * ============================================================================
 * • PERSONAL PATTERN-SOLVING FRAMEWORK NOTES (PRESERVED):
 * •
 * ============================================================================
 * • outer for loop -> rows
 * • inner for loop -> columns
 * •
 * 1. no. of lines = no. of rows = no. of times outer loop will run
 * •
 * 2. identify for every row no., how many columns are there, or types of
 * element in column
 * •
 * 3. what do you need to print
 * • Note: Try to find the formula relating rows and cols!
 * •
 * ============================================================================
 */
/*
 * •
 * ============================================================================
 * • CAUTION / COMMON PITFALLS:
 * •
 * ============================================================================
 * •
 * 1. Matching Space Width ("  " vs. " ") to Item Width ("* "):
 * •
 * • In pattern6 (right-aligned triangle) and pattern30 (number pyramid),
 * • each printed item ("* " or "3 ") is 2 characters wide, so each leading
 * • space MUST also be 2 characters ("  ").
 * •
 * • In pattern28 (full diamond), each row shifts by HALF an item width to
 * • center the pyramid, so leading spaces use 1 character (" ") while items
 * • use 2 characters ("* ").
 * •
 * 2. 0-Based vs. 1-Based Loop Bounds in Pattern 31:
 * • In pattern31, you switched from 1-based loops ('row = 1') to 0-based loops
 * • ('row = 0; row <= 2 * originalN - 2') so 'Math.min(row, col)' starts at
 * • distance 0 on the outer border—giving 'originalN - 0 = originalN' on the
 * • outermost ring! Mixing 1-based loops with that formula would shift all
 * • numbers off by 1.
 * •
 * 3. Multi-Digit Alignment in Pattern 30 / 31 for n >= 10:
 * • If 'n >= 10', two-digit numbers (10, 11) take 3 characters with a trailing
 * • space while single-digit numbers take 2, slightly shifting columns unless
 * • formatted with 'System.out.printf("%2d ", val)'.
 * •
 * ============================================================================
 */