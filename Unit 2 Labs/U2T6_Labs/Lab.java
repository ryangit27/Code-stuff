package U2T6_Labs;

public class Lab {
    public static void main(String[] args) {
        for ( int i = 1; i <= 6; i ++ ) {
            for ( int j = 1; j <= 5; j ++ ) {
                System.out.print( i * j + " " );
            }
        System.out.println("");
        }   

        for (int j = 0; j < 5; j++) {
            for (int i = 0; i <= j; i++) {
                System.out.print("*");
            }
            System.out.println();
            }


        for (int i = 1; i <= 6; i++) {
            for (int k = 1; k < i; k ++) {
                System.out.print(" ");
            }
            for (int j = 1; j < i; j ++) {
                System.out.print("*");
            }
            System.out.println("");
        }
        System.out.println("\n\n\n\n");
        for (int i = 1; i <= 6; i++) {
            String stars = "";
            for (int k = 1; k < i; k ++) {
                stars += "*";
                System.out.print(" ");
            }
            System.out.println(stars);
        }
        System.out.println("\n\n\n\n");
            int result = 0;
            int k = 0;
            while (k < 4) {
            int m = 0;
            while (m < 3) {  // nested while loop
                result++;
                m++;
                System.out.println("k " + k + ", m " + m);
            }
            k++;
            }
            System.out.println("result: " + result);
    }
}

