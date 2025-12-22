package Patterns;

public class Pattern2 {
    public static void main(String[] args) {

        int N=5;
        rightAngleTrianglePattern(N);

    }

    public static void rightAngleTrianglePattern(int N){
        for(int i =0; i<N;i++){

            for(int j =0;j<=i;j++){

                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
