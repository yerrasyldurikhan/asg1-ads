import java.util.Scanner;

public class task4 {

    public static int sumNumbers(Scanner sc, int n) {
        if (n == 0) {
            return 0;
        }
        int x = sc.nextInt();
        return x + sumNumbers(sc, n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        System.out.println(sumNumbers(sc, n));
    }
}