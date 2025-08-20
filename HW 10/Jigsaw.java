import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Jigsaw {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String firstLine = br.readLine();
        if (firstLine == null) {
            return;
        }
        
        
        String[] parts = firstLine.trim().split("\\s+");
        int k = Integer.parseInt(parts[0]);
        int n = Integer.parseInt(parts[1]);
    
        boolean[] have = new boolean[k + 1];
        int found = 0;
        
        for (int i = 0; i < n; i++) {
            String line = br.readLine();
            if (line == null) {
                break; 
            }
            int pieceId = Integer.parseInt(line.trim());
        
            if (pieceId >= 1 && pieceId <= k && !have[pieceId]) {
                have[pieceId] = true;
                found++;
                
                if (found == k) {
                    break;
                }
            }
        }
        
        if (found == k) {
            System.out.println("The puzzle is complete.");
        } else {
            int missing = k - found;
            System.out.println("Missing " + missing + " jigsaw piece(s).");
        }
    }
}
