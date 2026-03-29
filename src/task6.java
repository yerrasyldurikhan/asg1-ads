import java.util.Scanner;

public class task6 {

    public static void printReverseStrings(Scanner sc, int n) {
        if (n == 0) {
            return;
        }

        String s = sc.nextLine();
        printReverseStrings(sc, n - 1);
        System.out.println(s);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = Integer.parseInt(sc.nextLine());
        printReverseStrings(sc, n);
    }
}