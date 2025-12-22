package Arrays;

public class MissingNumber {
//Better --> hashing
// optimal--> sumation or XOR
    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 5};
        int N=5;

        missingNumberXOR(arr,N);
        System.out.println(missingNumberXOR(arr,5));
    }

    public static int missingNumberBruteApproach(int[] arr,int N) {

        for (int i = 1; i <= N; i++) {
            boolean found = false;

            for (int j = 0; j < arr.length; j++) {
                if (arr[j] == i) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                return i;
            }
        }
        return -1;
    }

    public static int missingNumberHashing(int[] arr, int N) {

        boolean[] hash = new boolean[N + 1];

        for (int num : arr) {
            hash[num] = true;
        }

        for (int i = 1; i <= N; i++) {
            if (!hash[i]) {
                return i;
            }
        }
        return -1;
    }

    public static int missingNumberOptimalSumApproach(int[] arr, int N) {

        int expectedSum = N * (N + 1) / 2;
        int actualSum = 0;

        for (int num : arr) {
            actualSum = actualSum + num;
        }

        return expectedSum - actualSum;
    }

    public static int missingNumberXOR(int[] arr, int N) {

//        Use XOR properties:
//        a ^ a = 0
//        a ^ 0 = a

        int xor1 = 0;
        int xor2 = 0;

        for (int i = 1; i <= N; i++) {
            xor1 = xor1^i;
        }

        for (int num : arr) {
            xor2 = xor2^num;
        }

        return xor1 ^ xor2;
    }



}
