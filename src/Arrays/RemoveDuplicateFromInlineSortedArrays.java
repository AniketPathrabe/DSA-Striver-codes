package Arrays;

public class RemoveDuplicateFromInlineSortedArrays {

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 3, 5, 5, 6, 6, 7, 8, 8};

        int result = removeDuplicate(arr);

        System.out.print("Array after removing duplicates: ");
        for (int i = 0; i < result; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static int removeDuplicate(int[] arr){

        int i =0;
        for(int j = 1; j<arr.length; j++){

            if(arr[j] != arr[i]){

                arr[i+1]= arr[j];
                i++;
            }
        }
        return i+1;
    }
}
