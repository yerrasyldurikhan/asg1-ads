import java.util.Scanner;

public class task7 {

    public static void generate(int n, int k, String current) {
        if (n == 0) {
            System.out.println(current.trim());
            return;
        }

        generateNumbers(1, k, n, current);
    }

    public static void generateNumbers(int start, int k, int n, String current) {
        if (start > k) {
            return;
        }

        generate(n - 1, k, current + start + " ");
        generateNumbers(start + 1, k, n, current);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();

        generate(n, k, "");
    }
}