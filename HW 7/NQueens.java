import java.util.Scanner;

public class NQueens {
    private static int n;
    private static int[][] board;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of queens: ");
        int input = scanner.nextInt();
        scanner.close();

        int solutions = solve(input);
        System.out.println("The number of valid arrangements is " + solutions);
    }

    public static int solve(int size) {
        n = size;
        board = new int[n][n];
        return checkRow(0);
    }

    private static int checkRow(int row) {
        if (row == n) return 1;

        int count = 0;
        for (int col = 0; col < n; col++) {
            if (isValid(row, col)) {
                board[row][col] = 1;
                count += checkRow(row + 1);
                board[row][col] = 0;
            }
        }
        return count;
    }

    private static boolean isValid(int row, int col) {
        for (int i = 0; i < row; i++) {
            if (board[i][col] == 1) return false;
        }

        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 1) return false;
        }

        for (int i = row - 1, j = col + 1; i >= 0 && j < n; i--, j++) {
            if (board[i][j] == 1) return false;
        }

        return true;
    }
}
