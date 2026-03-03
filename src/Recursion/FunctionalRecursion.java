package Recursion;

public class FunctionalRecursion {

    public static void main(String[] args) {
       int ans= methodName(3);
        System.out.println(ans);
    }
    public static int methodName(int N){
        if(N==0){
            return 0 ;
        }
        return N + methodName(N-1);
    }
}
