package Arrays;

public class LeftRotateTheArrayInOnePlace {
    public static void main(String[] args) {
        int[] arr = {43,64,75,89,32,43,57,68,45};

        int[] resultInArrays = leftRotate(arr);

        for(int result: resultInArrays){
            System.out.print(result + " ");
        }
    }

    public static int[] leftRotate(int[] arr){
        int temp= arr[0];

        for(int i=1; i<arr.length; i++){
            arr[i-1]=arr[i];
        }
        arr[arr.length-1]=temp;
        return arr;
    }

}
