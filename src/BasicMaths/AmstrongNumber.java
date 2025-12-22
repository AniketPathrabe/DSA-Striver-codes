package BasicMaths;

public class AmstrongNumber {
    //sum of cube of number should be equal to number itself

    public static void main(String[] args) {
        amstrongLogic(153);
    }

    private static void amstrongLogic(int N) {
        int sum=0;
        int Original = N;
        while (N > 0) {
            int lastDigit = N % 10;
            sum = sum+(lastDigit* lastDigit* lastDigit);
            N = N / 10;
        }
        if (sum == Original) {
            System.out.println("Amstrong Number");
        } else {
            System.out.println("Not");
        }
    }
}
