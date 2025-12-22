package Recursion;

public class PrintNumbersNTimes {
    public static void main(String[] args) {
        methodName(1,5);
    }

    private static void methodName(int i, int N) {
        if(i>N){
            return;
        }
        System.out.println(i);

        methodName(i+1, N);
    }
}
