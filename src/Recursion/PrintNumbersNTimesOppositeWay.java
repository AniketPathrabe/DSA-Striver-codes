package Recursion;

public class PrintNumbersNTimesOppositeWay {
    public static void main(String[] args) {
        methodName(5);
    }

    private static void methodName(int i) {
        if(i<1){
            return;
        }
        System.out.println(i);

        methodName(i-1);
    }
}
