package Arrays;

import java.util.ArrayList;
import java.util.List;

public class IntersectionOfTwoSortedArray {

    public static void main(String[] args) {
        int[] arr1 = {1, 2, 2, 3, 3, 4, 5};
        int[] arr2 = {2, 3,3, 5, 6, 7};

        List<Integer> intersection = intersectionOptimalSolutionTwoPointer(arr1, arr2);
        System.out.println(intersection);

    }

    public static List<Integer> intersectionBruteForce(int[] arr1, int[] arr2) {

        List<Integer> result = new ArrayList<>();
        int[] visited = new int[arr2.length];

        for (int i = 0; i < arr1.length; i++) {

            for (int j = 0; j < arr2.length; j++) {

                if (arr1[i] == arr2[j] && visited[j] == 0) {
                    result.add(arr1[i]);
                    visited[j] = 1; // mark used
                    break;          // move to next arr1 element
                }

                if(arr2[j]>arr1[i])
                    break;
            }
        }
        return result;
    }


    public static List<Integer> intersectionOptimalSolutionTwoPointer(int[] arr1, int[] arr2){

        int i=0 , j=0;
        List<Integer> result = new ArrayList<>();
        while(i < arr1.length && j< arr2.length){

            if(arr1[i]< arr2[j]){
                i++;
            }
            else if(arr1[i]> arr2[j]){
                j++;
            }
            else{
                //arr[i]==arr[j]
               // if(result.isEmpty()|| result.get(result.size()-1) != arr1[i]){  //if don't want duplicates
                    result.add(arr1[i]);
               // }
                i++;
                j++;
            }
        }
        return result;
    }
}
