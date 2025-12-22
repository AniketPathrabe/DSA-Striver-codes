package Arrays;

public class LargestElements {
    public static void main(String[] args) {
        //  int[] arr = new int[5];
        int[] arr = {10, 25, 3, 99, 45, 67};

        int largest = arr[0];

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > largest) {
                largest = arr[i];
            }
        }
        System.out.println(largest);
    }
}

//time complexity -> O(N)
