public class BinaryHeap {
    public int[] data;   // data array
    public int numItems; // number of items stored in the data array

    public BinaryHeap() {
        data = new int[100];
        numItems = 0;
    }

    public void insert(int k) {
        if (numItems >= data.length) {
            resize();
        }
        data[numItems] = k;
        sift_up(numItems);
        numItems++;
    }

    public int remove_min() {
        if (numItems == 0) throw new IllegalStateException("Heap is empty.");
        int min = data[0];
        data[0] = data[numItems - 1];
        numItems--;
        sift_down(0);
        return min;
    }

    public int find_min() {
        if (numItems == 0) throw new IllegalStateException("Heap is empty.");
        return data[0];
    }

    public int size() {
        return numItems;
    }

    private void sift_up(int i) {
        while (i > 0 && data[parent(i)] > data[i]) {
            swap(i, parent(i));
            i = parent(i);
        }
    }

    private void sift_down(int i) {
        int minIndex = i;
        int left = left_child(i);
        int right = right_child(i);

        if (left < numItems && data[left] < data[minIndex]) {
            minIndex = left;
        }

        if (right < numItems && data[right] < data[minIndex]) {
            minIndex = right;
        }

        if (i != minIndex) {
            swap(i, minIndex);
            sift_down(minIndex);
        }
    }

    private void resize() {
        int[] newData = new int[data.length * 2];
        System.arraycopy(data, 0, newData, 0, data.length);
        data = newData;
    }

    private int parent(int i) {
        return (i - 1) / 2;
    }

    private int left_child(int i) {
        return 2 * i + 1;
    }

    private int right_child(int i) {
        return 2 * i + 2;
    }

    private void swap(int i, int j) {
        int temp = data[i];
        data[i] = data[j];
        data[j] = temp;
    }
}
