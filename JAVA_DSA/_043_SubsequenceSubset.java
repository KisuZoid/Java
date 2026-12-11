package Java.JAVA_DSA;

import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

/**
 * ============================================================================
 * ITERATIVE POWER SET (SUBSETS & SUBSETS WITH DUPLICATES — LEETCODE 78 & 90)
 * ============================================================================
 * 1. Iterative Subset Generation (Cascading Approach — subset(arr)):
 *    - Start with an empty subset inside 'outer': '[ [] ]'.
 *    - For each number 'num' in 'arr', snapshot the current size 'n = outer.size()',
 *      clone every existing list in 'outer' ('new ArrayList<>(outer.get(i))'),
 *      append 'num' to each clone, and add them to 'outer' (doubling size each step).
 * 2. Handling Duplicate Elements (subsetDuplicate(arr)):
 *    - Step 1: Sort the array ('Arrays.sort(arr)') so identical elements sit
 *      adjacent to one another.
 *    - Step 2: If 'arr[i] == arr[i - 1]', only append 'arr[i]' to the newly
 *      created subsets from the immediately preceding step ('start = end + 1'),
 *      skipping earlier subsets to prevent duplicate combinations.
 * 3. Time & Space Complexity:
 *    - Time Complexity  : O(N * 2^N) — 2^N subsets total, each taking up to O(N)
 *                         time to copy into a new ArrayList.
 *    - Space Complexity : O(N * 2^N) — storing all 2^N subsets of average length N/2.
 * ============================================================================
 */
public class _043_SubsequenceSubset {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. DISTINCT ELEMENTS SUBSETS (PRESERVED COMMENTED RUNNER + ACTIVE CALL)
        // --------------------------------------------------------------------
        // int[] arr = {1, 2, 3};
        // List<List<Integer>> ans = subset(arr);
        // for (List<Integer> list : ans){
        //     System.out.println(list);
        // }
        System.out.println("--- 1. Iterative Subsets of Distinct Array {1, 2, 3} ---");
        int[] arr = {1, 2, 3};
        System.out.println(subset(arr));

        // --------------------------------------------------------------------
        // 2. SUBSETS WITH DUPLICATE ELEMENTS (YOUR ACTIVE RUNNER)
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Iterative Subsets with Duplicates {1, 2, 2} ---");
        int[] arr1 = {1, 2, 2};
        List<List<Integer>> ans1 = subsetDuplicate(arr1);
        for (List<Integer> list1 : ans1) {
            System.out.println(list1);
        }

        // --------------------------------------------------------------------
        // 3. RECURSIVE BACKTRACKING SUBSETS (COUNTERPART EXAMPLE)
        // --------------------------------------------------------------------
        System.out.println("\n--- 3. Recursive Backtracking Subsets Counterpart {1, 2, 3} ---");
        List<List<Integer>> backtrackAns = new ArrayList<>();
        subsetsBacktrack(arr, 0, new ArrayList<>(), backtrackAns);
        System.out.println(backtrackAns);
    }

    // ------------------------------------------------------------------------
    // A. ITERATIVE SUBSETS FOR DISTINCT ELEMENTS (LEETCODE 78) -> O(N * 2^N)
    // ------------------------------------------------------------------------
    static List<List<Integer>> subset(int[] arr) {
        List<List<Integer>> outer = new ArrayList<>();

        outer.add(new ArrayList<>());

        for (int num : arr) {
            int n = outer.size();
            for (int i = 0; i < n; i++) {
                List<Integer> internal = new ArrayList<>(outer.get(i));
                internal.add(num);
                outer.add(internal);
            }
        }

        return outer;
    }

    // ------------------------------------------------------------------------
    // B. ITERATIVE SUBSETS HANDLING DUPLICATES (LEETCODE 90) -> O(N * 2^N)
    // ------------------------------------------------------------------------
    // Handling duplicates:
    // --> When finding a duplicate element, only add it into newly created subsets
    //     from the previous step ('start = end + 1').
    // --> Duplicates must be adjacent (via Arrays.sort); otherwise we cannot track
    //     which subsets were created at the previous level.
    static List<List<Integer>> subsetDuplicate(int[] arr) {
        Arrays.sort(arr);
        List<List<Integer>> outer = new ArrayList<>();
        outer.add(new ArrayList<>());

        int start = 0;
        int end = 0;

        for (int i = 0; i < arr.length; i++) {
            start = 0;

            // If current and previous element are the same, start after previous step's end
            if (i > 0 && arr[i] == arr[i - 1]) {
                start = end + 1;
            }
            end = outer.size() - 1;
            int n = outer.size();
            for (int j = start; j < n; j++) {
                List<Integer> internal = new ArrayList<>(outer.get(j));
                internal.add(arr[i]);
                outer.add(internal);
            }
        }

        return outer;
    }

    // ------------------------------------------------------------------------
    // C. COUNTERPART APPROACH: RECURSIVE BACKTRACKING SUBSETS
    // ------------------------------------------------------------------------
    static void subsetsBacktrack(int[] arr, int index, List<Integer> current, List<List<Integer>> result) {
        if (index == arr.length) {
            result.add(new ArrayList<>(current)); // Must snapshot a copy before backtracking!
            return;
        }

        // Choice 1: Include arr[index]
        current.add(arr[index]);
        subsetsBacktrack(arr, index + 1, current, result);

        // Backtrack (undo choice) & Choice 2: Exclude arr[index]
        current.remove(current.size() - 1);
        subsetsBacktrack(arr, index + 1, current, result);
    }
}

/*
 * ============================================================================
 * PERSONAL TIME & SPACE COMPLEXITY NOTES (PRESERVED):
 * ============================================================================
 * Time complexity:
 *     O(n * 2^n) --> 2^n is the total number of subsets of an array of size n,
 *                    and copying each subset takes up to O(n) time.
 *
 * Space complexity:
 *     O(2^n * n) --> 2^n subsets stored in 'outer', each up to size n.
 * ============================================================================
 */

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Snapshot 'int n = outer.size();' BEFORE the Inner Loop:
 *    Because 'outer.add(internal)' grows 'outer' inside the inner loop, writing
 *    'for (int i = 0; i < outer.size(); i++)' directly in the loop header would
 *    cause an infinite loop until OutOfMemoryError! Always cache 'int n = outer.size();'
 *    before the inner loop starts.
 *
 * 2. Why 'new ArrayList<>(outer.get(i))' Copy Constructor Is Essential:
 *    Writing 'List<Integer> internal = outer.get(i); internal.add(num);' would
 *    mutate the existing subset inside 'outer' instead of creating a new one!
 *    Passing 'outer.get(i)' into 'new ArrayList<>(...)' creates an independent copy.
 *
 * 3. Arrays.sort(arr) Mutates the Caller's Array In-Place:
 *    In 'subsetDuplicate(arr)', 'Arrays.sort(arr)' reorders the input array
 *    (e.g., {2, 1, 2} becomes {1, 2, 2}) so duplicates are grouped together.
 * ============================================================================
 */