package Java.JAVA_DSA;

import java.util.Arrays;

public class _039_MergeSort {
    public static void main(String[] args) {
        int[] arr = {5, 4, 3, 2, 1};
        arr = mergeSort(arr);
        System.out.println(Arrays.toString(arr));

        int[] arr2 = {5, 4, 3, 2, 1};
        mergeSortInPlace(arr2, 0, arr.length);
        System.out.println(Arrays.toString(arr2));
    }

    //using inplace without making copy
    static void mergeSortInPlace(int[] arr, int s, int e){
        if (e-s ==1){
            return;
        }
        
        int mid = (s+e)/2;

        mergeSortInPlace(arr, s, mid);
        mergeSortInPlace(arr, mid, e);

        mergeInPlace(arr, s, mid, e);
    }

    private static void mergeInPlace(int[] arr, int s, int m, int e){
        int[] mix = new int[e-s]; //new int[size] -> gives the size of an new array

        //pointer for all 3 array
        int i = s;
        int j = m;
        int k = 0;

        while (i < m && j < e){
            if (arr[i] < arr[j]){
                mix[k] = arr[i];
                i++;
            }else{
                mix[k] = arr[j];
                j++;
            }
            k++;
        }

        //if one of array is not complete
        while (i<m){
            mix[k] = arr[i];
            i++;
            k++;
        }

        while (j<e){
            mix[k] = arr[j];
            j++;
            k++;
        }

        // for (int l = 0; l<mix.length; l++){
        //     arr[s+l] = mix[l];
        // }
            //or
        System.arraycopy(mix, 0, arr, s+0, mix.length);
    }


    //using recurssion
    static int[] mergeSort(int[] arr){
        if (arr.length == 1){
            return arr;
        }

        int mid = arr.length/2;

        int[] left = mergeSort(Arrays.copyOfRange(arr, 0, mid)); // copyOfRange, Copies the specified range of the specified array into a new array
        int[] right = mergeSort(Arrays.copyOfRange(arr, mid, arr.length));

        return merge(left, right);
    }

    private static int[] merge(int[] first, int[] second){
        int[] mix = new int[first.length + second.length]; //new int[size] -> gives the size of an new array

        //pointer for all 3 array
        int i = 0;
        int j = 0;
        int k = 0;

        while (i < first.length && j < second.length){
            if (first[i] < second[j]){
                mix[k] = first[i];
                i++;
            }else{
                mix[k] = second[j];
                j++;
            }
            k++;
        }

        //if one of array is not complete
        //copy the remaining elements
        while (i<first.length){
            mix[k] = first[i];
            i++;
            k++;
        }

        while (j<second.length){
            mix[k] = second[j];
            j++;
            k++;
        }

        return mix;
    }
}

/*
    Logic:
        Divide array into two parts
        Gets both parts sorted via recurssion
        merge the sorted parts

    arr1 = {3, 5, 9, 19, 20}
    arr2 = {4, 6, 8}

    newArray = {3, 4, 5, 6, 8, 19, 32} <- merge arr1 and arr2 via comparing the same position value from both arr.

    complexity:
        - At every level, N elements are being merged together.
        - Total level is log(n)
        - Time complexity: O(n.Log(n)), Space Complexity: O(n)
*/
