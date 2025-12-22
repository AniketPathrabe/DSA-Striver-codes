package Patterns;

public class Pattern12 {
    public static void main(String[] args) {

        methodName(5);

    }

    public  static void methodName(int N){
        int spaces= 2 * (N-1);
        for(int i =1; i<=N; i++){

            //number
            for(int j=1;j<=i;j++){
                System.out.print(j);
            }

            //space
            for (int j = 1; j <= spaces; j++) {
                System.out.print(" ");
            }

            //number
            for(int j=i;j>=1;j--){
                System.out.print(j);
            }

            System.out.println();

            // Decrease spaces by 2 after each row
            spaces -= 2;

        }
    }

    }

