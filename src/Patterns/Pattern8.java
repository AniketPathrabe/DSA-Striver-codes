package Patterns;

public class Pattern8 {
    public static void main(String[] args) {

        pattern7(7);

    }

    public static void pattern7(int N) {
        for (int i = 0; i < N; i++) {

            for (int j = 0; j < i; j++) {
                System.out.print(" ");
            }
            for (int j = 0; j < 2 * N - (2 * i + 1); j++) {
                System.out.print("*");
            }
            for (int j = 0; j < i; j++) {
                System.out.print(" ");
            }
            System.out.println();
        }
    }
}

//two loop for space and one for star

//     *************  space star space
//      ***********
//       *********
//        *******
//         *****
//          ***
//           *
