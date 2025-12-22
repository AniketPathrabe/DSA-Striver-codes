package Arrays;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class UnionOfSortedArrays {

    public static void main(String[] args) {
        int[] arr1 = {1, 2, 2, 3, 4, 5};
        int[] arr2 = {2, 3, 5, 6, 7};

       List<?> union = unionSortedArrays(arr1, arr2);
        System.out.println(union);


        //unionUsingHashSet(arr1, arr2);

    }

    public static void unionUsingHashSet(int[] arr1, int[] arr2) {
        //bruteForce
        Set<Integer> set = new LinkedHashSet<>();

        for (int x : arr1) set.add(x);
        for (int x : arr2) set.add(x);

        System.out.println(set);
    }

    public static List<Integer> unionSortedArrays(int[] arr1, int[] arr2) {
//        Use two pointers:
//        One for arr1, one for arr2
//        Compare elements:
//        Add the smaller one
//        If equal, add only once and move both
//        Skip duplicates using: result.get(result.size() - 1) != value
        int i = 0;  int j = 0;

        List<Integer> result = new ArrayList<>();

        while (i < arr1.length && j < arr2.length) {

            if (arr1[i] < arr2[j]) {
                if (result.isEmpty() || result.get(result.size() - 1) != arr1[i]) {
                    result.add(arr1[i]);
                }
                i++;

            } else if (arr1[i] > arr2[j]) {
                if (result.isEmpty() || result.get(result.size() - 1) != arr1[i]) {
                    result.add(arr2[j]);
                }
                j++;

            }else { // arr1[i] == arr2[j]
                if (result.isEmpty() || result.get(result.size() - 1) != arr1[i]) {
                    result.add(arr1[i]);
                }
                i++;
                j++;
            }

            // Add remaining elements from arr1
            while(i< arr1.length){
                if(result.get(result.size()-1) != arr1[i]){
                    result.add(arr1[i]);
                }
                i++;
            }

            // Add remaining elements from arr2
            while(j< arr2.length){
                if(result.get(result.size()-1) != arr2[j]){
                    result.add(arr2[j]);
                }
                j++;
            }
        }
        return result;
    }
}








