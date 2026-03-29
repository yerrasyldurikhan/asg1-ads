import java.util.Scanner;

public class task5 {

    public static void printReverse(Scanner sc, int n) {
        if (n == 0) {
            return;
        }

        int x = sc.nextInt();
        printReverse(sc, n - 1);
        System.out.print(x + " ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        printReverse(sc, n);
    }
}