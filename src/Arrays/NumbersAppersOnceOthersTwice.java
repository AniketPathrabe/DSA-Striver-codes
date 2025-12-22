package Arrays;

import java.util.HashMap;
import java.util.Map;

public class NumbersAppersOnceOthersTwice {
    public static void main(String[] args) {
        int[] arr = {2,2,4,3,4,5,5};

        System.out.println(singleNumberXOROptimal(arr));

    }

    public static int singleNumberBruteForce(int[] arr) {
//        🔹 Idea
//        For each element, count how many times it appears.
//                The one with frequency 1 is the answer.
//🔹 Complexity
//        Time: O(N²) ❌
//        Space: O(1)
        for (int i = 0; i < arr.length; i++) {
            int count = 0;

            for (int j = 0; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                }
            }

            if (count == 1) {
                return arr[i];
            }
        }
        return -1;
    }

    public static int singleNumberHashMapBetter(int[] arr){
//        🔹 Idea
//        Store frequency of each number using a map.
//🔹 Complexity
//        Time: O(N)
//        Space: O(N) ❌

        Map<Integer,Integer> freqMap = new HashMap<>();

        for(int num: arr){
            freqMap.put(num, freqMap.getOrDefault(num, 0)+1);
        }

        for(Map.Entry<Integer,Integer> entry: freqMap.entrySet()){
           if(entry.getValue()==1){
               return entry.getKey();
           }
        }
        return -1;
    }

    public static int singleNumberXOROptimal(int[] arr){
//🔹 Idea
//        Use XOR properties:
//        a ^ a = 0
//        a ^ 0 = a
//        All duplicate numbers cancel out, leaving the unique number.
//🔹 Complexity
//        Time: O(N) ✅
//        Space: O(1) ✅
//        I prefer the XOR approach because it runs in linear time, uses constant space, and leverages the property that XOR of duplicate elements cancels out.
       int xor=0;
       for(int num: arr){
           xor = xor^num;
       }
       return xor;
    }

}
