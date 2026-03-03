package Arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RearrangeArrayBySign {
    //    Rearrange the array so that:
//    Positive and negative numbers appear alternately
//    Usually starts with positive
//    Relative order is preserved
//    Assume equal number of positives and negatives unless stated otherwise
    public static void main(String[] args) {
        int[] arr = {3, -2, 1, -5, -4, 6, 4, 5};
        System.out.println(Arrays.toString(ifPostiveAndNegativeAreNotEqual(arr)));
    }

    public static int[] rearrangeBySignBrute(int[] arr) {
//        🔹 Idea
//        Store all positive numbers in one list
//        Store all negative numbers in another list
//        Put them back into the array alternately
//🔹 Complexity
//        Time: O(N)
//        Space: O(N)

        List<Integer> positive = new ArrayList<>();
        List<Integer> negative = new ArrayList<>();

        for (int num : arr) {
            if (num > 0) positive.add(num);
            else negative.add(num);
        }

        int i = 0;
        for (int index = 0; index < arr.length; index++) {
            if (index % 2 == 0) {
                arr[index] = positive.get(i);
            } else {
                arr[index] = negative.get(i);
                i++;
            }
        }
        return arr;
    }

    public static int[] rearrangeBySignBetter(int[] arr) {
//🔹 Idea
//        Create a new array
//        Place positive numbers at even indices
//        Place negative numbers at odd indices
//        Preserve order naturally
//🔹 Complexity
//        Time: O(N)
//        Space: O(N)
        int[] result = new int[arr.length];
        int posIndex = 0, negIndex = 1;

        for (int num : arr) {
            if (num > 0) {
                result[posIndex] = num;
                posIndex += 2;
            } else {
                result[negIndex] = num;
                negIndex += 2;
            }
        }
        return result;
    }

    public static void rearrangeBySignOptimal(int[] arr) {
//🔹 Idea
//        Traverse the array
//        At each index:
//        Even index → positive expected
//        Odd index → negative expected
//        If misplaced:
//        Search forward for the correct sign
//        Right-rotate elements to fix position
//        Preserve relative order
//🔹 Complexity
//        Time: O(N²) (due to rotations)
//        Space: O(1)
        int n = arr.length;
//copy paste this code, please go through again and understand
        for (int i = 0; i < n; i++) {

            if (i % 2 == 0 && arr[i] < 0) {
                int j = i + 1;
                while (j < n && arr[j] < 0) j++;
                if (j == n) return;
                rightRotate(arr, i, j);
            } else if (i % 2 == 1 && arr[i] > 0) {
                int j = i + 1;
                while (j < n && arr[j] > 0) j++;
                if (j == n) return;
                rightRotate(arr, i, j);
            }
        }
    }

    private static void rightRotate(int[] arr, int start, int end) {
        int temp = arr[end];
        for (int i = end; i > start; i--) {
            arr[i] = arr[i - 1];
        }
        arr[start] = temp;
    }

    public static int[] ifPostiveAndNegativeAreNotEqual(int[] arr) {
//🔹 Complexity
//        Time: O(N)
//        Space: O(1)
        List<Integer> positive = new ArrayList<>();
        List<Integer> negative = new ArrayList<>();

        for (int num : arr) {
            if (num > 0) positive.add(num);
            else negative.add(num);
        }

        int i = 0, j = 0, k = 0;

        // Step 1: alternate as long as both exist
        while (i < positive.size() && j < negative.size()) {
            arr[k++] = positive.get(i++);
            arr[k++] = negative.get(j++);
        }

        // Step 2: append remaining positives
        while (i < positive.size()) {
            arr[k++] = positive.get(i++);
        }

        // Step 3: append remaining negatives
        while (j < negative.size()) {
            arr[k++] = negative.get(j++);
        }

        return arr;
    }

}
