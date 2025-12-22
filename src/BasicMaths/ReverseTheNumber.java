package BasicMaths;

public class ReverseTheNumber {

    public static void main(String[] args) {
        int N =5864;
        int reverseNumber=0;
        while (N>0){
            int lastDigit= N%10;
            reverseNumber = (reverseNumber*10)+ lastDigit;
            N = N/10;
        }
        System.out.println(reverseNumber);
    }
}
