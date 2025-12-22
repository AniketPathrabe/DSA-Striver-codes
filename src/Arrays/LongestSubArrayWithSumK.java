package Arrays;

public class LongestSubArrayWithSumK {
    public static void main(String[] args) {

        int[] arr = {3,4,5,4,3,5,2,1,3,1,1,1,1,1,1};
        int K =7;
        System.out.println(longestSubArrayBrute(arr,K));
    }

    public static int longestSubArrayBrute(int[] arr, int K){

        int maxLen =0;
        for(int i = 0; i<arr.length; i++){
            int sum =0;
            for(int j =i; j<arr.length;j++){

                sum = sum+ arr[j];

                if(sum ==K){
                     maxLen = Math.max(maxLen, j - i +1);
                }
            }
        }
        return maxLen;
    }
}
