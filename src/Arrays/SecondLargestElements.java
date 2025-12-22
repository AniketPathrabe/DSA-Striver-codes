package Arrays;

public class SecondLargestElements {
    public static void main(String[] args) {

        int[] arr = {23, 45, 54, 65, 43,32};


        System.out.println(secondLargest(arr));
        System.out.println(secondSmallest(arr));
    }

    public static int secondLargest(int[] arr) {

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        //edge case
        if (arr.length < 2) {
            throw new IllegalArgumentException("Array must have at least two elements");
        }

        for (int num : arr) {
            if (num > largest) {
                secondLargest = largest;
                largest = num;
            } else if (num > secondLargest && num != largest) {
                secondLargest = num;
            }
        }
        //edge case
        if (secondLargest == Integer.MIN_VALUE) {
            throw new RuntimeException("No second largest element found");
        }

        return secondLargest;
    }

    public static int secondSmallest(int[] arr) {

        int smallest = Integer.MAX_VALUE;
        int secondSmallest = Integer.MAX_VALUE;

        for (int num : arr) {
            if (num < smallest) {
                smallest= num;
            }
            else if(num != smallest && num < secondSmallest){
                secondSmallest= num;
            }
        }
        return secondSmallest;
    }

}
