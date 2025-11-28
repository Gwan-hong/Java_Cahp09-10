package First_Java;

import java.util.Scanner;

public class even_odd {
    public static void main(String[] args) {
        Scanner stdin = new Scanner(System.in);
        int n = stdin.nextInt();
        if (n % 2 == 0) {
            System.out.printf("%d is even", n);
        }
    }
}
