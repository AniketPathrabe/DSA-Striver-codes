package Arrays;

import java.util.Arrays;

import static java.util.Collections.swap;

public class SortArrayofZerosOnesTwos_DutchNationalFlagAlgorithm {

    public static void main(String[] args) {

        int[] arr = {0,1,1,0,1,2,1,2,0,0,0};

        System.out.println("Before Sorting"  + Arrays.toString(arr));

        sort012Optimal_DutchNationalFlagAlgorithm(arr);
        System.out.println("After Sorting"  + Arrays.toString(arr));
    }


    public static void sort012BruteForce(int[] arr) {

        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));

        // you can any sorting algorithm  Time: O(N log N)
    }

    public static int[] sort012Counting(int[] arr) {
//🔹 Idea
//        Count how many 0s, 1s, and 2s are present
//        Overwrite the array accordingly
//🔹 Complexity
//        Time: O(N)
//        Space: O(1) ✅
        int count0 = 0;
        int count1 = 0;
        int count2 = 0;

        for (int num : arr) {
            if (num == 0) count0++;
            else if (num == 1) count1++;
            else count2++;
        }

        int index = 0;

        for (int i = 0; i < count0; i++) {
            arr[index++] = 0;
        }
        for (int i = 0; i < count1; i++) {
            arr[index++] = 1;
        }
        for (int i = 0; i < count2; i++) {
            arr[index++] = 2;
        }
        return arr;
    }

    public static void sort012Optimal_DutchNationalFlagAlgorithm(int[] arr){

        int low = 0; int mid =0; int high = arr.length-1;
        while (mid <= high){

            if(arr[mid]==0){
                swap(arr,low, mid);
                low++;
                mid++;
            }
            else if(arr[mid]==1){
                mid++;
            }
            else{  // arr[mid]==2
                swap(arr, mid, high);
                high--;
            }
        }
    }

    private static void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
