package BasicMaths;

public class GCD {
//Gretest common divisor or Highest Common Factor
    public static void main(String[] args) {
        methodName2(9, 12);
    }

    public static void methodName(int N1, int N2) {

        int gcd = 1;
        for (int i = 1; i < Math.min(N1, N2); i++) {

            if (N1 % i == 0 && N2 % i == 0) {
                gcd = i;
            }
        }
        System.out.println(gcd);

    }

    public static void methodName2(int N1, int N2) {

        int gcd = 1;
        for (int i = Math.min(N1,N2); i >=1; i--) {

            if (N1 % i == 0 && N2 % i == 0) {
                gcd = i;
                break;
            }
        }
        System.out.println(gcd);

    }
}
