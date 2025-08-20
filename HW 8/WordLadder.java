import java.io.*;
import java.util.*;

public class WordLadder {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // Load dictionary
        Set<String> dict = new HashSet<>();
        try (BufferedReader f = new BufferedReader(new FileReader("dictionary4.txt"))) {
            String w;
            while ((w = f.readLine()) != null) {
                dict.add(w.trim());
            }
        }

        System.out.print("Enter the start word: ");
        String start = br.readLine().trim();
        System.out.print("Enter the end word: ");
        String end = br.readLine().trim();

        if (!dict.contains(start) || !dict.contains(end) || start.length() != end.length()) {
            System.out.println("Impossible!");
            return;
        }

        Queue<String> queue = new LinkedList<>();
        Map<String, String> prev = new HashMap<>();
        queue.offer(start);
        prev.put(start, null);

        boolean found = false;
        while (!queue.isEmpty()) {
            String word = queue.poll();
            if (word.equals(end)) { found = true; break; }
            char[] arr = word.toCharArray();
            for (int i = 0; i < arr.length; i++) {
                char orig = arr[i];
                for (char c = 'a'; c <= 'z'; c++) {
                    if (c == orig) continue;
                    arr[i] = c;
                    String next = new String(arr);
                    if (dict.contains(next) && !prev.containsKey(next)) {
                        prev.put(next, word);
                        queue.offer(next);
                    }
                }
                arr[i] = orig;
            }
        }

        if (!found) {
            System.out.println("Impossible!");
        } else {
            List<String> path = new ArrayList<>();
            for (String at = end; at != null; at = prev.get(at)) {
                path.add(at);
            }
            Collections.reverse(path);
            System.out.println("Possible!");
            for (String w2 : path) {
                System.out.println(w2);
            }
        }
    }
}