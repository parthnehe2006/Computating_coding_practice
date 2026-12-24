
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for (int a = 4; a <= n; a++) {
            int b = n - a;

            if (!isPrime(a) && !isPrime(b)) {
                System.out.println(a + " " + b);
                break;
            }
        }
    }

    static boolean isPrime(int x) {
        if (x < 2) return false;

        for (int i = 2; i * i <= x; i++) {
            if (x % i == 0) return false;
        }

        return true;
    }
}
