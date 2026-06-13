import java.util.Scanner;

public class Main {
    static void factors(int n, int i) {
        if (i > n)
            return;

        if (n % i == 0)
            System.out.print(i + " ");

        factors(n, i + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        factors(n, 1);
    }
}