package Java.JAVA_DSA;

import java.util.Arrays;

public class _040_QuickSort {
    public static void main(String[] args) {
        int[] arr = {2, 3, 1};
        quickSort(arr, 0, arr.length-1);
        System.out.println(Arrays.toString(arr));

        Arrays.sort(arr); // Implementation Note: The sorting algorithm is a Dual-Pivot Quicksort by Vladimir Yaroslavskiy, Jon Bentley, and Joshua Bloch. This algorithm offers O(n log(n)) performance on all data sets, and is typically faster than traditional (one-pivot) Quicksort implementations.
    }

    static void quickSort(int[] nums, int low, int hi){
        if (low >= hi){
            return;
        }

        int s = low;
        int e = hi;
        int m = s + (e-s) / 2;
        int pivot = nums[m];

        while (s<=e){
            //also a reason why if it is already sorted, it will not swap
            while (nums[s] < pivot){
                s++;
            }
            while (nums[e]> pivot){
                e--;
            }

            if (s<=e){
                int temp = nums[s];
                nums[s] = nums[e];
                nums[e] = temp;

                s++;
                e--;
            }
        }

        //now my pivot is at correct index, please sort two halves now
        quickSort(nums, low, e);
        quickSort(nums, s, hi);

    }
}
/*
    Logic:
        choose pivot, -> choose any element as pivot. 
        -> after first pass, all the element less that pivot will be at LHS of pivot.
        and all the element more that pivot will be at RHS of pivot.

        here, after every path, pivot is at its correct possision after every pass

        # How to pick pivot:
            - Random element
            - Corner element
            - middle element
            
        rec relation: T(n) = T(k) + T(n-k-1) + O(n)
        
        when k is 0, worst case => one side of pivot is empty. => T(n) = T(n-1) + O(n) -> TC: O(n^2)

        Best case:
            T(n) = T(n/2) + T(n/2) + O(n)

    Note:
        1. Not stable
        2. In plane i.e. why prefered for arrays instead of merge sort., merge sort is better in linked list due to memory allocation (not continuous)

    Hybrid Sorting algorithm(Tim sort):
        merge sort + insertion sort(works well with partially sorted data)


*/
