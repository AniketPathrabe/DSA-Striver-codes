package Sorting;
//Selection Sort repeatedly finds the smallest element from the unsorted part of the array and places it at the correct position.
//Think of it like this:
//You select the smallest number
//You put it in the front
//Then you repeat this for the remaining part
//Selection Sort repeatedly selects the smallest element from the unsorted part and swaps it with the first unsorted position.
public class SelectionSort {

    public static void main(String[] args) {
        int[] arr = {64, 25, 12, 22, 11};

        selectionSort(arr);

        // Print sorted array
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }

    public static void selectionSort(int[] arr) {
        int n = arr.length;

        // One by one move boundary of unsorted part
        for (int i = 0; i < n - 1; i++) {

            int minIndex = i;  // Assume current index has minimum

            // Find smallest in unsorted part
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }

            // Swap smallest with current position
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }
    }
}
