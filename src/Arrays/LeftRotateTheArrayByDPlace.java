package Arrays;

import java.util.Arrays;

public class LeftRotateTheArrayByDPlace {
    public static void main(String[] args) {

        int[] arr = {1,2,3,3,5,5,6,6,7,8,8};
        int N = arr.length;
        int d = 3;

//        BruteApproachStriver(arr, N, d);
//        for (int x : arr) {
//            System.out.print(x + " ");
//        }

         rotateLeft(arr, N,d);
        System.out.println(Arrays.toString(arr));

    }


    public static void rotateLeftBrute(int[] arr, int d) {

        int n = arr.length;

        for (int i = 0; i < d; i++) {
            int first = arr[0];

            for (int j = 0; j < n - 1; j++) {
                arr[j] = arr[j + 1];
            }

            arr[n - 1] = first;
        }
    }

    public static void BruteApproachStriver(int[]arr,int N, int d){

            d = d % N; // in case d > N

            // 1. Store first d elements in temp
            int[] temp = new int[d];
            for (int i = 0; i < d; i++) {
                temp[i] = arr[i];
            }

            // 2. Shift remaining elements to the left
            for (int i = d; i < N; i++) {
                arr[i - d] = arr[i];
            }

            // 3. Put temp elements at the end
            int index = 0;
            for (int i = N - d; i < N; i++) {
                arr[i] = temp[i-(N-d)];
               // arr[i] = temp[index++];
            }
        }


    //Optimal Approach
    public static void rotateLeft(int[] arr, int N, int d){

        N= arr.length;
        d=d%N;

        reverse(arr,0,d-1);
        reverse(arr, d,N-1);
        reverse(arr, 0,N-1);
    }

    private static void reverse(int[] arr, int start, int end) {

        while(start< end){

            int temp = arr[start];
            arr[start]= arr[end];
            arr[end]= temp;
            start++;
            end--;
        }
    }

}
