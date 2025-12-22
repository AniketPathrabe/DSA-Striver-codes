package BasicMaths;

public class PrimeNumberCheck {

    //exactly 2 factorial;  1 and number itself

    public static void main(String[] args) {
        methodName2SquareRoot(17);
    }

    //this is brute force approach; time complexity is O(N)
    public static void methodName(int N) {
        int count = 0;
        for (int i = 1; i <= N; i++) {
            if (N % i == 0) {
                count++;
            }
        }
        if (count == 2) {
            System.out.println("it a prime number");

        } else {
            System.out.println("not");
        }

    }

    //loop till squareRoot of Number; time complexity is O(√N)
    public static void methodName2SquareRoot(int N) {
        if (N <= 1) {
            System.out.println("Not prime");
            return;
        }

        for (int i = 2; i * i <= N; i++) {
            if (N % i == 0) {
                System.out.println("Not prime");
                return;
            }
        }

        System.out.println("It's a prime number");
    }

}
