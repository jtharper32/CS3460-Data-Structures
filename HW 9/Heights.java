import java.io.*;

public class Heights {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String[] first = br.readLine().trim().split("\\s+");
        int n = Integer.parseInt(first[0]);
        int q = Integer.parseInt(first[1]);
        int[] built = new int[n];
        for (int i = 0; i < n; i++) {
            built[i] = Integer.parseInt(br.readLine().trim());
        }
        
        quickSort(built, 0, n - 1);
        
        for (int i = 0; i < q; i++) {
            int h = Integer.parseInt(br.readLine().trim());
            int x = findNextSmaller(built, h);
            System.out.println(h + " " + x);
        }
    }
    
    private static void quickSort(int[] a, int lo, int hi) {
        if (lo < hi) {
            int p = partition(a, lo, hi);
            quickSort(a, lo, p - 1);
            quickSort(a, p + 1, hi);
        }
    }

    private static int partition(int[] a, int lo, int hi) {
        int pivot = a[hi];
        int i = lo;
        for (int j = lo; j < hi; j++) {
            if (a[j] < pivot) {
                swap(a, i, j);
                i++;
            }
        }
        swap(a, i, hi);
        return i;
    }
    
    private static void swap(int[] a, int i, int j) {
        int tmp = a[i];
        a[i] = a[j];
        a[j] = tmp;
    }
    
    private static int findNextSmaller(int[] a, int h) {
        int lo = 0, hi = a.length - 1;
        int best = 0; 
        while (lo <= hi) {
            int mid = lo + ((hi - lo) >> 1);
            if (a[mid] < h) {
                best = a[mid];
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return best;
    }
}
