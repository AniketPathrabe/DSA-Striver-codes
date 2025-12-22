package Recursion;

public class backTrack {
    public static void main(String[] args) {

        methodName(5);
    }

    private static void methodName(int i) {
        if(i<1){
            return;
        }
        methodName(i-1);
        System.out.println(i);
    }
}
