package Patterns;

public class Pattern6 {
    public static void main(String[] args) {

        int N=5;
        methodName(N);

    }

    public static void methodName(int N){
        for(int i =1; i<N+1;i++){

            for(int j =1;j<=N-i+1;j++){

                System.out.print(j +" ");
            }
            System.out.println();
        }
    }
}
