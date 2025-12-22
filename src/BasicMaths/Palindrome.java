package BasicMaths;
//The palindrome string in Java is a string that is known to stay the same when read in a backward or forward direction.

public class Palindrome {
    public static void main(String[] args) {
        int N = 123321;
        int Original = N;
        int reverseNumber = 0;
        while (N > 0) {
            int lastDigit = N % 10;
            reverseNumber = (reverseNumber * 10) + lastDigit;
            N = N / 10;
        }
        if (reverseNumber == Original) {
            System.out.println("true");
        } else {
            System.out.println("false");
        }
    }
}
