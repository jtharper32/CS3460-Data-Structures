import java.util.Scanner;

public class Collatz {
    private static final int MAX_NUMBER = 100000000;
    private static final int[] collatzLengths = new int[MAX_NUMBER + 1];

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the range: ");
        long a = scanner.nextLong();
        long b = scanner.nextLong();
        scanner.close();

        long maxNumber = longestInRange(a, b);
        int maxLength = collatzLength(maxNumber);

        System.out.println("The number with the greatest Collatz length in this range: " + maxNumber);
        System.out.println("The Collatz length of " + maxNumber + " is " + maxLength);
    }

    public static int collatzLength(long n) {
        if (n == 1) return 1;

        int i = (int) n;
        if (n <= MAX_NUMBER && collatzLengths[i] != 0) {
            return collatzLengths[i];
        }

        int length;
        if (n % 2 == 0) {
            length = collatzLength(n / 2) + 1;
        } else {
            length = collatzLength(3 * n + 1) + 1;
        }

        if (n <= MAX_NUMBER) {
            collatzLengths[i] = length;
        }

        return length;
    }

    public static long longestInRange(long a, long b) {
        int maxCollatzLength = 0;
        long maxCollatzLengthNumber = a;

        for (long i = a; i <= b; i++) {
            int collatzLength = collatzLength(i);
            if (collatzLength > maxCollatzLength) {
                maxCollatzLength = collatzLength;
                maxCollatzLengthNumber = i;
            }
        }

        return maxCollatzLengthNumber;
    }
}
