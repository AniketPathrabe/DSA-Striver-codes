package Patterns;

public class Pattern1 {
    public static void main(String[] args) {

        RectangleStarPattern(4);
    }

    private static void RectangleStarPattern(int N) {
        for(int i =0; i<N; i++){

            for (int j =0; j<N; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
