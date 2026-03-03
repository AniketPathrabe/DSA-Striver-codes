package Arrays;

import java.util.HashMap;
import java.util.Map;

public class LongestSubArrayWithSumK {
    public static void main(String[] args) {

        int[] arr = {3, 4, 5, 4, 3, 5, 2, 1, 3, 1, 1, 1, 1, 1, 1};
        int K = 7;
        System.out.println(longestSubarrayOptimal(arr, K));
    }

    public static int longestSubArrayBrute(int[] arr, int K) {

        int maxLen = 0;
        for (int i = 0; i < arr.length; i++) {
            int sum = 0;
            for (int j = i; j < arr.length; j++) {

                sum = sum + arr[j];

                if (sum == K) {
                    maxLen = Math.max(maxLen, j - i + 1);
                }
            }
        }
        return maxLen;
    }

    public static int longestSubarrayBetter(int[] arr, int K) {
//🔹 Idea
//        Use prefix sum and a HashMap:
//        Store the first occurrence of each prefix sum
//        If prefixSum - K exists, a subarray with sum K is found
//🔹 Works for
//        Positive numbers
//        Negative numbers
//        Mixed numbers ✅
//🔹 Complexity
//        Time: O(N) ✅
//        Space: O(N) ❌
        Map<Integer, Integer> prefixMap = new HashMap<>();
        int prefixSum = 0;
        int maxLen = 0;

        for (int i = 0; i < arr.length; i++) {
            prefixSum += arr[i];

            // Case 1: subarray from index 0
            if (prefixSum == K) {
                maxLen = i + 1;
            }

            // Case 2: subarray exists in between
            if (prefixMap.containsKey(prefixSum - K)) {
                maxLen = Math.max(maxLen, i - prefixMap.get(prefixSum - K));
            }

            // Store only first occurrence
            prefixMap.putIfAbsent(prefixSum, i);
        }
        return maxLen;
    }

    public static int longestSubarrayOptimal(int[] arr, int K) {
//⚠️ Important:
//        This approach works ONLY when the array contains non-negative numbers (0 or positive).
//🔹 Idea
//        Expand window by moving right
//        Shrink window by moving left when sum exceeds K
//🔹 Complexity
//        Time: O(N) ✅
//        Space: O(1) ✅
        int left = 0, right = 0;
        int sum = 0;
        int maxLen = 0;

        while (right < arr.length) {

            sum += arr[right];   //go to next and add

            while (sum > K && left <= right) {
                sum = sum - arr[left];
                left++;
            }
            if (sum == K) {
                maxLen = Math.max(maxLen, right - left + 1);
            }
            right++;

        }
        return maxLen;
    }
}
