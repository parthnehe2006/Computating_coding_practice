
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int y = sc.nextInt();
        int w = sc.nextInt();

        int max = Math.max(y, w);
        int favorable = 6 - max + 1;

        int gcd = 1;
        for (int i = 1; i <= favorable; i++) {
            if (favorable % i == 0 && 6 % i == 0) {
                gcd = i;
            }
        }

        System.out.println(favorable / gcd + "/" + 6 / gcd);
    }
}
