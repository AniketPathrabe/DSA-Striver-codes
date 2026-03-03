package Arrays;

import java.util.HashMap;
import java.util.Map;

public class MajorityElements {
    //The Majority Element is the element that appears more than half the time in the array,
    // meaning it occurs more times than all other elements combined.
//    “If we keep canceling different elements pairwise, which element survives?”
//    Because:
//    Majority element cannot be fully canceled
//    Non-majority elements will cancel each other out
    public static void main(String[] args) {

        int[] arr = {7,7,5,7,1,5,7,5,5,7,7,5,5,5,5};

        System.out.println(majorityElementOpimalBoyer_Moore_Voting_Algoritm(arr));
    }

    public static int majorityElementBrute(int[] arr) {

//🔹 Idea
//        For every element, count how many times it appears.
//                If count > n/2, that element is the majority.
//🔹 Complexity
//        Time: O(N²) ❌
//        Space: O(1)
        int N = arr.length;
        for (int i = 0; i < N; i++) {
            int count = 0;
            for (int j = 0; j < N; j++) {

                if (arr[i] == arr[j]) {
                    count++;
                }
            }
            if (count > N / 2) {
                return arr[i];
            }
        }
        return -1;
    }

    public static int majorityElementHashMapBetter(int[] arr) {

        Map<Integer, Integer> freqMap = new HashMap<>();

        int N = arr.length;
        for (int num : arr) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
            if (entry.getValue() > N / 2) {
                return entry.getKey();
            }
        }
        return -1;
    }

    public static int majorityElementOpimalBoyer_Moore_Voting_Algoritm(int[] arr) {
//🔹 Idea
//        Maintain a candidate and a count
//        Increase count if same element
//        Decrease count if different
//        When count becomes 0, change candidate
//🔹 Complexity
//        Time: O(N)
//        Space: O(1) ✅
        int count = 0;
        int candidate = -1;

        // Phase 1: Find candidate/element
        for (int num : arr) {
            if (count == 0) {
                candidate = num;
                count++;
            } else if (candidate == num) {
                count++;    //if it equivalent, just increase count
            } else {
                count--;  //it will decrease count, and if it got 0, it will check again with count 0(if condition)
            }
        }

        // Phase 2: Verify candidate/element
        int count1 = 0;
        for (int num : arr) {
            if(candidate == num){
                count1++;
            }
        }

        return count1 > (arr.length / 2 ) ? candidate : -1;
    }
}










