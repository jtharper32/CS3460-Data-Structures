import java.io.*;

public class Islands {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        char[][] grid = new char[n][n];
        for (int i = 0; i < n; i++) {
            String line = br.readLine();
            for (int j = 0; j < n; j++) {
                grid[i][j] = line.charAt(j);
            }
        }

        boolean[][] visited = new boolean[n][n];
        int[] stackR = new int[n * n];
        int[] stackC = new int[n * n];

        int islands = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                
                if (grid[i][j] == '*' && !visited[i][j]) {
                    islands++;
                    int sp = 0;
                    stackR[sp] = i;
                    stackC[sp] = j;
                    sp++;
                    while (sp > 0) {
                        sp--;
                        int r = stackR[sp], c = stackC[sp];
                        if (visited[r][c]) continue;
                        visited[r][c] = true;
                    
                        for (int dr = -1; dr <= 1; dr++) {
                            for (int dc = -1; dc <= 1; dc++) {
                                if (dr == 0 && dc == 0) continue;
                                int rr = r + dr, cc = c + dc;
                                if (rr >= 0 && rr < n && cc >= 0 && cc < n
                                        && grid[rr][cc] == '*' && !visited[rr][cc]) {
                                    stackR[sp] = rr;
                                    stackC[sp] = cc;
                                    sp++;
                                }
                            }
                        }
                    }
                }
            }
        }

        System.out.println(islands);
    }
}
