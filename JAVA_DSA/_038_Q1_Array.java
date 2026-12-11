package Java.JAVA_DSA;

import java.util.ArrayList;

/**
 * ============================================================================
 * RECURSION ON ARRAYS: SORTED CHECK, LINEAR SEARCH & RETURNING ALL INDICES
 * ============================================================================
 * 1. Checking If Array Is Sorted Recursively (sort):
 *    - Base condition: When 'i == arr.length - 1', a single remaining element
 *      is trivially sorted -> return 'true'.
 *    - Recurrence: '(arr[i] < arr[i + 1]) && sort(arr, i + 1)' (uses short-circuit
 *      AND '&&' so recursion stops immediately at the first unsorted pair).
 * 2. Recursive Linear Search (linearSearch):
 *    - Checks if 'arr[index] == target'; if not, recurses at 'index + 1' until
 *      reaching the end of the array.
 * 3. Three Patterns for Collecting Multiple Matches (findAllIndex):
 *    - Pattern 1 (Static/External List): Mutates a class-level 'static ArrayList'.
 *    - Pattern 2 (Pass List in Argument — Optimal): Passes the SAME Heap reference
 *      down every call -> O(N) time, O(N) recursion stack space.
 *    - Pattern 3 (Create List Inside Body & Merge Upward — VVI Concept): Creates a
 *      fresh 'new ArrayList<>()' on every call, collects 'ansFromBelowCalls' as
 *      the stack unwinds, and merges via 'newlist.addAll(ansFromBelowCalls)'.
 * ============================================================================
 */
// Array is sorted or not using recursion
public class _038_Q1_Array {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. RECURSIVE CHECK: IS ARRAY SORTED? & LINEAR SEARCH
        // --------------------------------------------------------------------
        System.out.println("--- 1. Sorted Check & Recursive Linear Search Output ---");
        int[] array = {1, 2, 3, 4, 8, 8, 6};
        System.out.println("Is {1, 2, 3, 4, 8, 8, 6} sorted? " + helper(array));
        System.out.println("Is 6 present in array?            " + helper(array, 6));

        // --------------------------------------------------------------------
        // 2. FIND ALL INDICES: WAY 1 (EXTERNAL STATIC LIST)
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Find All Indices of 8 (Way 1: Static List) ---");
        findAllIndex(array, 8, 0);
        System.out.println("Static list result:               " + list);

        // --------------------------------------------------------------------
        // 3. FIND ALL INDICES: WAY 2 (PASSING ARRAYLIST AS ARGUMENT)
        // --------------------------------------------------------------------
        System.out.println("\n--- 3. Find All Indices of 8 (Way 2: List Argument) ---");
        ArrayList<Integer> newList = new ArrayList<>();
        System.out.println("With pre-created newList:         " + findAllIndex(array, 8, 0, newList));

        // or (passing an inline new ArrayList directly)
        System.out.println("With inline new ArrayList<>():    " + findAllIndex(array, 8, 0, new ArrayList<Integer>()));

        // --------------------------------------------------------------------
        // 4. FIND ALL INDICES: WAY 3 (NO LIST ARGUMENT — MERGING FROM BELOW)
        // --------------------------------------------------------------------
        System.out.println("\n--- 4. Find All Indices of 8 (Way 3: Return & Merge Upward) ---");
        System.out.println("findAllIndex2 result:             " + findAllIndex2(array, 8, 0));

        // --------------------------------------------------------------------
        // 5. INDEX-RETURNING RECURSIVE LINEAR SEARCH (COUNTERPART EXAMPLE)
        // --------------------------------------------------------------------
        System.out.println("\n--- 5. Index-Returning Linear Search Counterpart ---");
        System.out.println("First index of 8:                 " + linearSearchIndex(array, 8, 0));
        System.out.println("First index of 99 (not found):    " + linearSearchIndex(array, 99, 0));
    }

    // ------------------------------------------------------------------------
    // A. CHECK IF ARRAY IS STRICTLY SORTED (ASCENDING)
    // ------------------------------------------------------------------------
    static boolean helper(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return true;
        }
        return sort(arr, 0);
    }

    static boolean sort(int[] arr, int i) {
        if (arr.length - 1 == i) {
            return true;
        }
        return (arr[i] < arr[i + 1]) && (sort(arr, i + 1));

        // Alternative verbose if-else draft (Preserved):
        // if (arr[i] < arr[i + 1]) {
        //     return sort(arr, i + 1);
        // }
        // return false;
    }

    // ------------------------------------------------------------------------
    // B. RECURSIVE LINEAR SEARCH (RETURNS BOOLEAN)
    // ------------------------------------------------------------------------
    // Linear search with recursion
    static boolean helper(int[] arr, int target) {
        if (arr == null || arr.length == 0) {
            return false;
        }
        return linearSearch(arr, target, 0);
    }

    static boolean linearSearch(int[] arr, int target, int index) {
        if (arr[index] == target) {
            return true;
        }
        if (index == arr.length - 1) {
            return false;
        }
        return (linearSearch(arr, target, index + 1));
    }

    // ------------------------------------------------------------------------
    // C. FIND ALL INDICES — WAY 1: MUTATING AN EXTERNAL STATIC ARRAYLIST
    // ------------------------------------------------------------------------
    static ArrayList<Integer> list = new ArrayList<>();

    static void findAllIndex(int[] arr, int target, int index) {
        if (index == arr.length) {
            return;
        }
        if (arr[index] == target) {
            list.add(index);
        }
        findAllIndex(arr, target, index + 1);
    }

    // ------------------------------------------------------------------------
    // D. FIND ALL INDICES — WAY 2: PASSING ARRAYLIST REFERENCE IN ARGUMENTS
    // ------------------------------------------------------------------------
    // Second approach (All recursive calls share the exact same Heap ArrayList object)
    static ArrayList<Integer> findAllIndex(int[] arr, int target, int index, ArrayList<Integer> newlist) {
        if (index == arr.length) {
            return newlist;
        }
        if (arr[index] == target) {
            newlist.add(index);
        }
        return findAllIndex(arr, target, index + 1, newlist);
    }

    // ------------------------------------------------------------------------
    // E. FIND ALL INDICES — WAY 3 (VVI): NO LIST ARGUMENT, MERGE FROM BELOW
    // ------------------------------------------------------------------------
    // VVI concept: Situation: 1. Return the list, 2. Don't take it in argument.
    // Challenge: Return type is ArrayList, so every recursive call generates a new list!
    // Solution: Collect the list returned from deeper calls ('ansFromBelowCalls')
    //           and append its elements to the current frame's list via 'addAll()'.
    static ArrayList<Integer> findAllIndex2(int[] arr, int target, int index) {
        ArrayList<Integer> newlist = new ArrayList<>();

        if (index == arr.length) {
            return newlist;
        }

        // This will contain the answer from this single function call only
        if (arr[index] == target) {
            newlist.add(index);
        }

        // Add answers collected from all deeper calls below this stack frame
        ArrayList<Integer> ansFromBelowCalls = findAllIndex2(arr, target, index + 1);
        newlist.addAll(ansFromBelowCalls);

        return newlist;
    }

    // ------------------------------------------------------------------------
    // F. COUNTERPART HELPER: RECURSIVE LINEAR SEARCH RETURNING FIRST INDEX
    // ------------------------------------------------------------------------
    static int linearSearchIndex(int[] arr, int target, int index) {
        if (arr == null || index == arr.length) {
            return -1;
        }
        if (arr[index] == target) {
            return index;
        }
        return linearSearchIndex(arr, target, index + 1);
    }
}

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Strict Ascending (<) vs. Non-Decreasing (<=) in sort():
 *    Using 'arr[i] < arr[i + 1]' checks for STRICTLY increasing order (so
 *    {1, 2, 2, 3} returns 'false'). If duplicate adjacent values are allowed
 *    in a sorted array, use 'arr[i] <= arr[i + 1]'.
 *
 * 2. Empty Array Guard in sort() & linearSearch():
 *    If an empty array ('new int[0]') is passed directly to 'sort(arr, 0)' or
 *    'linearSearch(arr, target, 0)', 'arr.length - 1' equals -1, so 'i == -1'
 *    is false and 'arr[0]' throws ArrayIndexOutOfBoundsException! Always guard
 *    'arr.length == 0' in the wrapper helper (or use 'index == arr.length').
 *
 * 3. Performance Trade-Off of findAllIndex2 (Way 3) vs. findAllIndex (Way 2):
 *    While 'findAllIndex2' is a crucial conceptual pattern for recursion trees,
 *    creating a new 'ArrayList' on every call and calling 'addAll()' repeatedly
 *    incurs O(N^2) copying overhead in the worst case—whereas passing 'newlist'
 *    as an argument (Way 2) runs in O(N) time and shares a single object!
 * ============================================================================
 */