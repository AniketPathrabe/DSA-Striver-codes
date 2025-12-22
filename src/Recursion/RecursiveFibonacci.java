package Recursion;

public class RecursiveFibonacci {
    public static void main(String[] args) {

        System.out.println(fibonacci(8));
    }

    public static int fibonacci(int N){

        if(N <= 1){
            return N;
        }

//        f(n) = f(n-1)+f(n-2)
        int last = fibonacci(N-1);
        int secondLast = fibonacci(N-2);

        return last+secondLast;
    }

}
