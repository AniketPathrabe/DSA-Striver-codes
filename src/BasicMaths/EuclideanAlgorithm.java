package BasicMaths;

public class EuclideanAlgorithm {
    public static void main(String[] args) {
//        int a = 56;
//        int b = 98;
//        System.out.println("GCD = " + gcd(a, b));

        methodName(56,98);

    }

    //striverLogic
    public static void methodName(int a , int b){
        while(a > 0 && b > 0){
            if(a>b){
                a = a%b;
            }else {
                b= b%a;
            }
        }
        if(a==0){
            System.out.println("gcd is "+b);
        }else{
            System.out.println("gcd is "+ a);
        }

    }
    //ChatGPT logic
    public static int gcd(int a, int b) {
        while (b != 0) {
            int rem = a % b;
            a = b;
            b = rem;
        }
        return a;
    }

}
