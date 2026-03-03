package Arrays;

public class MaximumSubArraySum_Kadane {

    public static void main(String[] args) {

        int[] arr ={3,4,5,-3,-9,-4,3,6,9,-6};
        System.out.println(maxSubarraySumKadaneOptimal(arr));
    }

    public static int maxSubarraySumBrute(int[] arr) {

        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            int sum = 0;

            for (int j = i; j < arr.length; j++) {
                sum += arr[j];
                maxSum = Math.max(maxSum, sum);
            }
        }
        return maxSum;
    }

    public static int maxSubarraySumPrefixBetter(int[] arr) {

        int n = arr.length;
        int[] prefix = new int[n];
        prefix[0] = arr[0];

        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }

        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                int subarraySum = prefix[j] - (i > 0 ? prefix[i - 1] : 0);
                maxSum = Math.max(maxSum, subarraySum);
            }
        }
        return maxSum;
    }

    public static int maxSubarraySumKadaneOptimal(int[] arr) {
//        At every index, you make one decision:
//        Should I continue the previous subarray, or start a new subarray from here?
        int currentSum = arr[0];
        int maxSum = arr[0];

        for (int i = 1; i < arr.length; i++) {

            // Decide whether to start new subarray or extend previous one
            currentSum = Math.max(arr[i], currentSum + arr[i]);

            // Update global maximum
            maxSum = Math.max(maxSum, currentSum);
        }
        return maxSum;
    }
  //check if all negative in arrays, return empty array
  //striver solution
}
