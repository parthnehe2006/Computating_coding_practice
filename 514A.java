
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();

        for (int i = 0; i < s.length(); i++) {
            int digit = s.charAt(i) - '0';
            int inverted = 9 - digit;

            if (i == 0 && inverted == 0) {
                continue;
            }

            if (inverted < digit) {
                s = s.substring(0, i) + inverted + s.substring(i + 1);
            }
        }

        System.out.println(s);
    }
}
