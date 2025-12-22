package Recursion;

public class PrintNto1UsingBacktracking {

    public static void main(String[] args) {
        methodName(1, 5);   // start from 1, end at N
    }

    private static void methodName(int i, int N) {
        if (i > N) {
            return;
        }

        methodName(i + 1, N);   // go forward
        System.out.println(i); // print while coming back (backtracking)
    }
}
