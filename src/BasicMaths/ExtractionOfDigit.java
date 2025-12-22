package BasicMaths;

public class ExtractionOfDigit {
//doing modules only
    public static void main(String[] args) {
        methodName(5534);
    }

    public static void methodName(int N){
        int count = 0;
        
        while( N > 0){
            int lastDigit = N%10;
            count = count +1;
            N= N/10;
        }
            System.out.println(count);
    }
}
