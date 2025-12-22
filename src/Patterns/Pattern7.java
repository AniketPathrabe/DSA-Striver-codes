package Patterns;

public class Pattern7 {
    public static void main(String[] args) {

        pattern7(7);

    }
    public static void pattern7(int N){
        for(int i =0; i<N; i++){

            for(int j =0; j< N-i-1; j++){
                System.out.print(" ");
            }
            for(int j =0; j< 2*i+1; j++){
                System.out.print("*");
            }
            for(int j =0; j< N-i-1; j++){
                System.out.print(" ");
            }
            System.out.println();
        }
    }
}

//            *      space star space
//           ***    N-i-1  2*i+1  N-i-1
//          *****
//         *******
//        *********
