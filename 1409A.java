
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int a = sc.nextInt();
            int b = sc.nextInt();

            int diff = Math.abs(a - b);

            System.out.println((diff + 9) / 10);
        }

        sc.close();
    }
}
