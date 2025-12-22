package Patterns;

public class Pattern15 {
    public static void main(String[] args) {

        methodName(5);
    }

    private static void methodName(int N) {

        for(int i =0; i< N; i++){

            for(char c ='A'; c <= 'A'+(N-i-1); c++){
                System.out.print(c + " ");
            }
            System.out.println();
        }
    }


}
