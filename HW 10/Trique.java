import java.io.*;

public class Trique {
    static class Node {
        int val; Node next, prev;
        Node(int v) { val = v; }
    }

    static class TriqueDeque {
        Node front, back; int size;

        void pushFront(int v) {
            Node n = new Node(v);
            if (size++ == 0) front = back = n;
            else { n.next = front; front.prev = n; front = n; }
        }

        void pushBack(int v) {
            Node n = new Node(v);
            if (size++ == 0) front = back = n;
            else { back.next = n; n.prev = back; back = n; }
        }

        void pushMid(int v) {
            Node n = new Node(v);
            int mid = (size + 1) / 2;
            if (size == 0) front = back = n;
            else {
                Node curr = front;
                for (int i = 0; i < mid - 1; i++)
                    curr = curr.next;
                n.next = curr.next;
                n.prev = curr;
                if (curr.next != null) curr.next.prev = n;
                curr.next = n;
                if (n.next == null) back = n;
            }
            size++;
        }

        int get(int i) {
            Node curr = front;
            for (int idx = 0; idx < i; idx++)
                curr = curr.next;
            return curr.val;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader r = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);
        TriqueDeque t = new TriqueDeque();
        String line;
        while ((line = r.readLine()) != null) {
            if (line.isEmpty()) continue;
            String[] p = line.split(" ");
            switch (p[0]) {
                case "push_back": t.pushBack(Integer.parseInt(p[1])); break;
                case "push_front": t.pushFront(Integer.parseInt(p[1])); break;
                case "push_mid": t.pushMid(Integer.parseInt(p[1])); break;
                case "get": out.println(t.get(Integer.parseInt(p[1]))); break;
                case "end": out.flush(); return;
            }
        }
        out.flush();
    }
}
