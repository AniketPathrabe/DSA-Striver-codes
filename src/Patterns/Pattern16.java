package Patterns;

public class Pattern16 {
    public static void main(String[] args) {
        methodName(5);
    }

    private static void methodName(int N) {

        for(int i =0; i<=N; i++){
            char c =(char) ('A'+ i);
            for(int j = 0; j<=i; j++){
                System.out.print(c);
            }
            System.out.println();
        }
    }
}

///complete all patterns ; check playlist of striver ; and revise all pattern once
