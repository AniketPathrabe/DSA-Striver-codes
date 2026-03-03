package Arrays;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSum {

    public static void main(String[] args) {
//        int[] arr = {3, 4, 5, 4, 3, 5, 2, 1, 3, 1, 1, 1, 1, 1, 1};
//        int target = 7;

       int[] arr = {1, 3, 4, 7, 8, 9};
       int target = 11;

        System.out.println(Arrays.toString(twoSumSortedTwoPointerApproachOptimal(arr, target)));

    }

    public static int[] twoSumBrute(int[] arr, int target){
// 🔹 Idea
//   Check every pair of numbers and see if their sum equals target.
//🔹 Complexity
//        Time: O(N²) ❌
//        Space: O(1)
        for(int i =0; i<arr.length; i++){

            for(int j =i+1; j<arr.length; j++){

                if(arr[i]==arr[j]){
                    continue;
                }
                if(arr[i] + arr[j] == target){
                    return new int[] {i,j};
                }
            }
        }
        return new int[] {-1,-1};
    }

    public static int[] twoSumHashMapBetter_AndOptimalforUnSorted(int [] arr, int target){
//🔹 Idea
//        Store elements in a map while iterating:
//        Key → number
//        Value → index
//        Check if target - current already exists
//🔹 Complexity
//        Time: O(N) ✅
//        Space: O(N) ❌
        Map<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<arr.length; i++){
            int complement = target - arr[i];

            if(map.containsKey(complement)){
                return new int[] {map.get(complement), i};
            }
            map.put(arr[i], i);    //Stores the current number and its index. This happens after checking to avoid using the same element twice
        }

        return new int[] {-1,-1};
    }

    public static int[] twoSumSortedTwoPointerApproachOptimal(int[] arr, int target){
//🔹 Idea
//        Use two pointers: left & right
//        Move pointers based on sum comparison
//🔹 Complexity
//        Time: O(N) ✅
//        Space: O(1) ✅
//🔹 Java Code (Returns TRUE / Values, Not Indices)
        int left =0;  int right = arr.length-1;

        while (left < right){

            int sum = arr[left] + arr[right];  //very first and very last element ko add karna hai

            if(sum == target){
                return new int[]{arr[left], arr[right]};  //Return the values that sum to target

               // return new int[]{left, right};  //Return the indices (only valid if array is originally sorted)

            }
            else if(sum < target){
                left++;              // agar sum kam hai target se toh left pointer increase karege
            }
            else{
                right--;          //agar jayda hai toh right se kam karge , array sorted hai
            }
        }
        return new int[]{-1,-1};

    }
}
