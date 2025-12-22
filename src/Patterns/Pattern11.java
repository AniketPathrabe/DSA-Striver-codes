package Patterns;

public class Pattern11 {
    public static void main(String[] args) {

        methodName(5);
    }


    public static void methodName(int N) {
        int start;
        for(int i =0;i<N; i++){
            if(i % 2 ==0){
                start =1;
            }
            else start = 0;

            for (int j =0 ; j<=i ; j++){

                System.out.print(start +" ");
                start = 1-start;  //flip
            }
            System.out.println();
        }

    }
}
