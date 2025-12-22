package Recursion;

import java.util.Arrays;

public class ReverseArray {
    public static void main(String[] args) {
        // Input array
        int[] arr = {1, 2, 3, 4, 5};

        // Call the reverseArray function
        int[] result = reverseArray(arr);

        // Print the reversed array
        System.out.print("Reversed Array: ");
        for (int num : result) {
            System.out.print(num + " ");
        }
        System.out.println();

    }
    // Function to reverse an array
    public static int[] reverseArray(int[] arr) {
        // Get the length of the input array
        int n = arr.length;

        // Create a new array of same size to store reversed elements
        int[] ans = new int[n];

        // Loop to fill ans[] from the back of arr[]
        for (int i = 0; i < n; i++) {
            // Place elements from the end of arr into the start of ans
            ans[i] = arr[n - 1 - i];
        }

        // Return the reversed array
        return ans;
    }
}

