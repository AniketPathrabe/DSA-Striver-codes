package Recursion;

public class palindromeForString {
    public static void main(String[] args) {

        String s = "maddam";

        System.out.println(methodName(0,s));
    }
    public static boolean methodName(int i, String s){

        if(i > s.length()/2){
            return true;
        }

        if(s.charAt(i) != s.charAt(s.length()-i-1)){
            return false;
        }
        return methodName(i+1,s);
    }
}
