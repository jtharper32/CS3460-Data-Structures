import java.util.Scanner;

public class Closest {

    static class Node {
        double x, y;
        Node next;

        Node(double x, double y, Node next) {
            this.x = x;
            this.y = y;
            this.next = next;
        }
    }

    public static void main(String[] args) {
        final int b = 1000;           
        double gridMax = 1000000.0;         
        double cellSize = gridMax / b;    

        Node[][] grid = new Node[b][b];

        Scanner sc = new Scanner(System.in);
        while (sc.hasNextDouble()) {
            double x = sc.nextDouble();
            if (!sc.hasNextDouble()) break;
            double y = sc.nextDouble();

            int cellX = (int) (x / cellSize);
            int cellY = (int) (y / cellSize);
            if (cellX >= b) cellX = b - 1;
            if (cellY >= b) cellY = b - 1;

            grid[cellX][cellY] = new Node(x, y, grid[cellX][cellY]);
        }
        sc.close();

        double closestSquared = Double.MAX_VALUE;

        for (int i = 0; i < b; i++) {
            for (int j = 0; j < b; j++) {
                for (Node n1 = grid[i][j]; n1 != null; n1 = n1.next) {
                    for (int di = -1; di <= 1; di++) {
                        for (int dj = -1; dj <= 1; dj++) {
                            int ni = i + di;
                            int nj = j + dj;
                            if (ni < 0 || ni >= b || nj < 0 || nj >= b)
                                continue;
                            for (Node n2 = grid[ni][nj]; n2 != null; n2 = n2.next) {
                                if (n1 == n2) continue;
                                double dx = n1.x - n2.x;
                                double dy = n1.y - n2.y;
                                double distSq = dx * dx + dy * dy;
                                if (distSq < closestSquared) {
                                    closestSquared = distSq;
                                }
                            }
                        }
                    }
                }
            }
        }
        double closest = Math.sqrt(closestSquared);
        System.out.println(closest);
    }
}
