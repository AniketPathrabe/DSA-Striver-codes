package Recursion;

public class PrintNameNTimes  {
    public static void main(String[] args) {
        methodName(1,3);
    }

    private static void methodName(int i, int N) {
        if(i>N){
            return;
        }
        System.out.println("raj");

        methodName(i+1, N);
    }
}
