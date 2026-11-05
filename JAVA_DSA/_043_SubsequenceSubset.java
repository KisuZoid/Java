package Java.JAVA_DSA;

import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

public class _043_SubsequenceSubset {
    public static void main(String[] args) {
        // int[] arr = {1, 2, 3};
        // List<List<Integer>> ans = subset(arr);
        // for (List<Integer> list : ans){
        //     System.out.println(list);
        // }

        int[] arr1 = {1, 2, 2};
        List<List<Integer>> ans1 = subsetDuplicate(arr1);
        for (List<Integer> list1 : ans1){
            System.out.println(list1);
        }

    }

    static List<List<Integer>> subset(int[] arr){
        List<List<Integer>> outer = new ArrayList<>();

        outer.add(new ArrayList<>());

        for (int num : arr){
            int n = outer.size();
            for (int i = 0; i < n; i++){
                List<Integer> internal = new ArrayList<>(outer.get(i));
                internal.add(num);
                outer.add(internal);
            }
        }

        return outer;
    }

    //handling duplicte 
    // --> when find a duplicate element, then only add it into newly created subset of previous step.
    // --> duplicates have to be together, if not then we can't find duplicate occur at what level.
    static List<List<Integer>> subsetDuplicate(int[] arr){
        Arrays.sort(arr);
        List<List<Integer>> outer = new ArrayList<>();
        outer.add(new ArrayList<>());

        int start = 0;
        int end = 0;

        for (int i = 0; i < arr.length; i++){
            start = 0;

            //if current and previous element is same, s = e+1;
            if (i>0 && arr[i] == arr[i-1]){
                start = end + 1;
            }
            end = outer.size() - 1;
            int n = outer.size();
            for (int j = start; j < n; j++){
                List<Integer> internal = new ArrayList<>(outer.get(j));
                internal.add(arr[i]);
                outer.add(internal);
            }
        }

        return outer;
    }
}

/*
    Time complexity:
        O(n * 2^n) --> 2^n is total number of subset of array n.

    Space complexity:
        O(2^n * n)
*/
