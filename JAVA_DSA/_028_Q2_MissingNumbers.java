package Java.JAVA_DSA;

// https://leetcode.com/problems/find-all-numbers-disappeared-in-an-array/description/
/*
    [1, N] => index = value - 1
    [0, N] => index = value
*/

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * ============================================================================
 * LEETCODE 448: FIND ALL NUMBERS DISAPPEARED IN AN ARRAY (CYCLIC SORT)
 * ============================================================================
 * 1. Problem Statement: Given an array 'nums' of 'n' integers where
 *    'nums[i]' is in the range [1, n], return a List of all integers in [1, n]
 *    that do NOT appear in 'nums' (some elements appear twice, others once).
 * 2. Cyclic Sort Strategy (1-Based Index Mapping: correct = nums[i] - 1):
 *    - Place every number 'v' at index 'v - 1'.
 *    - Because 'nums[i] != nums[correct]' checks VALUE equality rather than
 *      index equality, when a duplicate value is encountered whose target slot
 *      already holds that same value, it safely skips ('i++') without looping
 *      infinitely.
 *    - After sorting, the duplicate numbers sit trapped inside the indices
 *      belonging to the missing numbers.
 * 3. Collecting Missing Numbers:
 *    - Scan 'index' from 0 to 'nums.length - 1'.
 *    - Anywhere 'nums[index] != index + 1', add 'index + 1' to the result list.
 * 4. Time & Space Complexity: O(N) time and O(1) auxiliary space (excluding
 *    the returned output List).
 * ============================================================================
 */
public class _028_Q2_MissingNumbers {

    // ------------------------------------------------------------------------
    // MAIN METHOD: TEST RUNNER (COUNTERPART ADDITION FOR LOCAL EXECUTION)
    // ------------------------------------------------------------------------
    public static void main(String[] args) {
        System.out.println("--- LeetCode 448: Find All Disappeared Numbers Output ---");
        _028_Q2_MissingNumbers solver = new _028_Q2_MissingNumbers();

        int[] nums = {4, 3, 2, 7, 8, 2, 3, 1};
        System.out.println("Input array : " + Arrays.toString(nums));
        List<Integer> missing = solver.findDisappearedBumbers(nums);
        System.out.println("After Cyclic Sort : " + Arrays.toString(nums));
        System.out.println("Missing numbers   : " + missing); // Expected: [5, 6]
    }

    // ------------------------------------------------------------------------
    // A. CYCLIC SORT SOLUTION -> O(N) TIME, O(1) AUXILIARY SPACE
    // ------------------------------------------------------------------------
    public List<Integer> findDisappearedBumbers(int[] nums) {
        int i = 0;
        while (i < nums.length) {
            int correct = nums[i] - 1;
            if (nums[i] != nums[correct]) {
                swap(nums, i, correct);
            } else {
                i++;
            }
        }

        List<Integer> ans = new ArrayList<>();
        for (int index = 0; index < nums.length; index++) {
            if (nums[index] != index + 1) {
                ans.add(index + 1);
            }
        }

        return ans;
    }

    // ------------------------------------------------------------------------
    // B. HELPER: SWAP TWO ELEMENTS IN-PLACE BY INDEX
    // ------------------------------------------------------------------------
    static void swap(int[] arr, int first, int second) {
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
    }
}

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Why 'if (nums[i] != nums[correct])' Prevents Infinite Loops on Duplicates:
 *    In arrays with duplicates like {4, 3, 2, 7, 8, 2, 3, 1}, when 'i' points
 *    to the second '2' (at index 5), 'correct = 2 - 1 = 1'. Because index 1
 *    ALREADY contains '2', 'nums[5] != nums[1]' (2 != 2) is FALSE, so 'else { i++; }'
 *    advances cleanly. Never replace 'nums[i] != nums[correct]' with 'i != correct'!
 *
 * 2. Adding 'index + 1' (NOT 'index' and NOT 'nums[index]'):
 *    - 'index' is 0-based, whereas the range is [1, N] -> so the missing value
 *      is 'index + 1'.
 *    - 'nums[index]' holds the DUPLICATE number sitting in that slot (which is
 *      useful if the problem asks for duplicate numbers instead!).
 *
 * 3. LeetCode Method Signature Name Note:
 *    Your method is named 'findDisappearedBumbers' (with a 'B' instead of 'N')—
 *    it compiles and runs 100% identically locally, just keep LeetCode's exact
 *    method name 'findDisappearedNumbers' when submitting on the platform.
 * ============================================================================
 */