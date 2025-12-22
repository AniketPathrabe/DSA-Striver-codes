package Patterns;

public class Pattern13 {
    public static void main(String[] args) {

        methodName(5);
    }

    private static void methodName(int N) {

        int num =1;
        for(int i =1 ;i <= N; i++){

            for(int j=1; j<=i;j++){

                System.out.print(num + " ");
                num = num+1;
            }
            System.out.println();
        }
    }
}
