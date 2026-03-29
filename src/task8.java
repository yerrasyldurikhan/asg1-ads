import java.util.Scanner;

public class task8 {

    public static void fillSpiral(int[][] a, int top, int bottom, int left, int right, int num) {
        if (top > bottom || left > right) {
            return;
        }

        num = fillTop(a, top, left, right, num);
        num = fillRight(a, right, top + 1, bottom, num);

        if (top < bottom) {
            num = fillBottom(a, bottom, right - 1, left, num);
        }

        if (left < right) {
            num = fillLeft(a, left, bottom - 1, top + 1, num);
        }

        fillSpiral(a, top + 1, bottom - 1, left + 1, right - 1, num);
    }

    public static int fillTop(int[][] a, int row, int col, int right, int num) {
        if (col > right) {
            return num;
        }
        a[row][col] = num;
        return fillTop(a, row, col + 1, right, num + 1);
    }

    public static int fillRight(int[][] a, int col, int row, int bottom, int num) {
        if (row > bottom) {
            return num;
        }
        a[row][col] = num;
        return fillRight(a, col, row + 1, bottom, num + 1);
    }

    public static int fillBottom(int[][] a, int row, int col, int left, int num) {
        if (col < left) {
            return num;
        }
        a[row][col] = num;
        return fillBottom(a, row, col - 1, left, num + 1);
    }

    public static int fillLeft(int[][] a, int col, int row, int top, int num) {
        if (row < top) {
            return num;
        }
        a[row][col] = num;
        return fillLeft(a, col, row - 1, top, num + 1);
    }

    public static void printMatrix(int[][] a, int i, int j, int n) {
        if (i == n) {
            return;
        }
        if (j == n) {
            System.out.println();
            printMatrix(a, i + 1, 0, n);
            return;
        }

        System.out.print(a[i][j] + " ");
        printMatrix(a, i, j + 1, n);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[][] a = new int[n][n];

        fillSpiral(a, 0, n - 1, 0, n - 1, 1);
        printMatrix(a, 0, 0, n);
    }
}