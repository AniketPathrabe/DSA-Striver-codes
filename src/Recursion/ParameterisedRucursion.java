package Recursion;

import java.sql.SQLOutput;

public class ParameterisedRucursion {

    //    sum on num
    public static void main(String[] args) {

        methodName(3,0);
    }

    public static void methodName( int i, int sum){
        if(i<1){
            System.out.println(sum);
            return;
        }
        methodName(i-1,sum +i);
    }
}

