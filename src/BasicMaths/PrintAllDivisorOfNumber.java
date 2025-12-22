package BasicMaths;

public class PrintAllDivisorOfNumber {
    //36 --> all number between 1 to 36 which is completly divisible by 36 is divisor of 36

    public static void main(String[] args) {
        methodName(36);
    }

    public static void methodName(int N){

        for(int i = 1; i<=N; i++){

            if(N%i == 0){
                System.out.print(i+ " ");
            }
        }
    }
}
// one more approach take squareroot of N and loop till squareroot
