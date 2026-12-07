package U2T5_Labs;

public class U1T5 {
    public static void main(String[] args) {
        // Lab U1T5

        System.out.println("first thing");
        for (int i = 1; i<=10; i++) {
            System.out.println(i);
        }

        System.out.println("\n\nnext thing");
        for (int i = 1; i<11; i++) {
            System.out.println(i);
        }

        System.out.println("\n\nthis thing:");

        for (int i = 15; i>=0; i--) {
            System.out.println(i);
        }

        System.out.println("\n\nfollowing thing");
        for (int i = 15; i!=-1; i--) {
            System.out.println(i);
        }

        System.out.println("\n\nfinal thing");
        for (int i = 0; i<=20; i++) {
            if (i%2 == 0) {
                System.out.println(i);
            }
        }

        System.out.println("\n\nthing after final thing");
        for (int i = 0; i<=20; i=i+2) {
            System.out.println(i);
        }

        for (int count = 5; count < 10; count++) {
        System.out.print(count + " ");
        }

        for (int i = 20; i >= 0; i = i - 3) {
        System.out.print(i + " ");
        }

        int sum = 0;
        int x = 5;
        for (int i = 0; i < 10 + x; i += 2) {
        sum += i;
        }
        System.out.println(sum);

        int j = 0;
        int sum2 = 0;
        for (int i = 6; j <= i; i--) {
        j++;
        sum2 += i + j;
        }
        System.out.println(sum2);

        int num = 100;
        for (int count = 1; count <= num; count++) {
        System.out.print(num + " ");
        num = num / 2;
        }

        String print = "Print Me!";

        for(int i = 0; i < print.length(); i++) {
        System.out.println(print.substring(i, i + 1));
        }

        StringLoops loops = new StringLoops();
        System.out.println("--- testing CountCharacters ---");
        System.out.println(loops.countCharacters("a", "Apples and banana"));
        System.out.println(loops.countCharacters("A", "Apples and banana"));
        System.out.println(loops.countCharacters("!", "Hello! Nice day!"));
        System.out.println(loops.countCharacters("g", "Hello! Nice day!"));
        System.out.println("\n---testing reverseString ---");
        System.out.println(loops.reverseString("hello!"));
        System.out.println(loops.reverseString("Apples and bananas"));
        System.out.println("C");
    }
}
