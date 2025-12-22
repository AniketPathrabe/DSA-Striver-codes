package Patterns;

public class Pattern4 {
    public static void main(String[] args) {

        int N=5;
        rightAngleTriangleWithSameNumbers(N);

    }

    public static void rightAngleTriangleWithSameNumbers(int N){
        for(int i =1; i<N;i++){

            for(int j =1;j<=i;j++){

                System.out.print(i+ " ");
            }
            System.out.println();
        }
    }
}
