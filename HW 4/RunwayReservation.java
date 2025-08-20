import java.util.Scanner;

public class RunwayReservation {

    static BST bst = new BST();
    static int currentTime = 0;
    static int k;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        k = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < n; i++) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) continue;

            String[] parts = line.split("\\s+");
            char type = parts[0].charAt(0);

            if (type == 'r') {
                int reqTime = Integer.parseInt(parts[1]);
                Request request = new Request('r', reqTime, parts[2], parts[3], parts[4], parts[5]);
                handleReservation(request);
            } else if (type == 't') {
                int advance = Integer.parseInt(parts[1]);
                currentTime += advance;
                System.out.println("Current time = " + currentTime + " units");
                flushReservations();
            }
        }

        if (bst.min() != null) {
            currentTime = bst.max().time;
            System.out.println("Current time = " + currentTime + " units");
            flushReservations();
        }
    }

    private static void handleReservation(Request req) {
        Node pred = bst.pred(req.time);
        Node succ = bst.succ(req.time);

        if ((pred == null || req.time - pred.time >= k) && (succ == null || succ.time - req.time >= k)) {
            bst.insert(req.time, req);
        }
    }

    private static void flushReservations() {
        while (bst.min() != null && bst.min().time <= currentTime) {
            Node node = bst.min();
            System.out.println(node.req.airline);
            bst.delete(node.time);
        }
    }
}