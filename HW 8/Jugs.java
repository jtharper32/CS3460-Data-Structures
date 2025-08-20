import java.util.*;

public class Jugs {
    private static int A, B, C, N;
    private static boolean[][] visited;
    private static int[][] previous;
    private static String[][] operation;
    private static boolean solved = false;
    private static int endA, endB;

    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);
        System.out.print("Enter A: ");
        A = kb.nextInt();
        System.out.print("Enter B: ");
        B = kb.nextInt();
        System.out.print("Enter C: ");
        C = kb.nextInt();
        kb.close();

        N = Math.max(A, B) + 1;
        visited = new boolean[N][N];
        previous = new int[N][N];
        operation = new String[N][N];

        dfs(0, 0);

        if (!solved) {
            System.out.println("Impossible!");
        } else {
            System.out.println("Possible!");
            printSolution();
        }
    }

    private static void dfs(int a, int b) {
        if (solved || visited[a][b]) return;
        visited[a][b] = true;
        if (a + b == C) {
            solved = true;
            endA = a;
            endB = b;
            return;
        }
        // A: Fill Jug 1
        tryMove(A, b, a, b, "A");
        // B: Fill Jug 2
        if (!solved) tryMove(a, B, a, b, "B");
        // C: Empty Jug 1
        if (!solved) tryMove(0, b, a, b, "C");
        // D: Empty Jug 2
        if (!solved) tryMove(a, 0, a, b, "D");
        // E: Pour Jug1 -> Jug2
        if (!solved) {
            int pour = Math.min(a, B - b);
            tryMove(a - pour, b + pour, a, b, "E");
        }
        // F: Pour Jug2 -> Jug1
        if (!solved) {
            int pour = Math.min(b, A - a);
            tryMove(a + pour, b - pour, a, b, "F");
        }
    }

    private static void tryMove(int na, int nb, int pa, int pb, String op) {
        if (na >= 0 && na < N && nb >= 0 && nb < N && !visited[na][nb]) {
            previous[na][nb] = pa * N + pb;
            operation[na][nb] = op;
            dfs(na, nb);
        }
    }

    private static void printSolution() {
        List<int[]> seq = new ArrayList<>();
        List<String> ops = new ArrayList<>();
        int a = endA, b = endB;
        while (!(a == 0 && b == 0)) {
            String op = operation[a][b];
            ops.add(op);
            seq.add(new int[]{a, b});
            int code = previous[a][b];
            a = code / N;
            b = code % N;
        }
        Collections.reverse(ops);
        Collections.reverse(seq);
        for (int i = 0; i < ops.size(); i++) {
            String op = ops.get(i);
            int[] st = seq.get(i);
            String desc;
            switch (op) {
                case "A": desc = "Fill Jug 1"; break;
                case "B": desc = "Fill Jug 2"; break;
                case "C": desc = "Empty Jug 1"; break;
                case "D": desc = "Empty Jug 2"; break;
                case "E": desc = "Pour Jug 1 -> Jug 2"; break;
                case "F": desc = "Pour Jug 2 -> Jug 1"; break;
                default: desc = "";
            }
            System.out.printf("%s: %s [a = %d, b = %d]\n", op, desc, st[0], st[1]);
        }
    }
}
