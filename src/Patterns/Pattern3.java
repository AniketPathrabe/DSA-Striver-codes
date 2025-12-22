package Patterns;

public class Pattern3 {
    public static void main(String[] args) {

        int N=5;
        rightAngleTriangleWithNumbers(N);

    }

    public static void rightAngleTriangleWithNumbers(int N){
        for(int i =1; i<N;i++){

            for(int j =1;j<=i;j++){

                System.out.print(j+ " ");
            }
            System.out.println();
        }
    }
}
