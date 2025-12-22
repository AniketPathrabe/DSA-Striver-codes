package Arrays;

public class MovesZeroToEnd {
    //two pointer approach
    public static void main(String[] args) {

        int[] arr = {3, 4, 4, 0, 5, 6, 7, 0, 9, 0, 3};

        int[] result = MovesZerosOptimalStriver(arr);
        for (int num : result) {
            System.out.print(num + " ");
        }
    }


    public static int[] MoveZerosBruteApproach(int[] arr) {

        int[] temp = new int[arr.length];

        int index = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                temp[index] = arr[i];
                index++;
            }
        }
        for (int i = 0; i < arr.length; i++) {
            arr[i] = temp[i];
        }
        return arr;
    }

    public static int[] MovesZerosOptimalStriver(int[] arr) {
        int N = arr.length;

        int j = -1;
        // Step 1: Find the index of first zero
        for (int i = 0; i < N; i++) {

            if (arr[i] == 0) {
                j = i;
                break;
            }
        }

        // If there is no zero, array is already fine
        if (j == -1) {
            return arr;
        }

        // Step 2: From j+1 to end, whenever we find a non-zero,
        // swap it with position j, and move j forward
        for (int i = j + 1; i < N; i++) {
            if (arr[i] != 0) {
                // swap arr[i] and arr[j]
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                j++;
            }
        }

        return arr;
    }

    public static int[] moveZerosOptimalSimpler(int[] arr) {
        int index = 0;

        // Move non-zeros to front
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                arr[index] = arr[i];
                index++;
            }
        }

        // Fill remaining with zeros
        while (index < arr.length) {
            arr[index] = 0;
            index++;
        }
        return arr;
    }

}
