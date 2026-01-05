import java.util.*;
import java.io.File;
import java.io.FileNotFoundException;


public class PriorityQueueHeap implements PriorityQueue {

    private Store[] heap;
    private int size;

    public PriorityQueueHeap() {
        heap = new Store[16];
        size = 0;
    }

    public PriorityQueueHeap(PriorityQueueHeap other) {
        this.heap = new Store[other.size + 1];
        this.size = other.size;
        for (int i = 1; i <= other.size; i++) {
            if (other.heap[i] == null)
                this.heap[i] = null;
            else
                this.heap[i] = other.heap[i].copyInstance();
        }
    }

    public PriorityQueueHeap copyInstance() {
        return new PriorityQueueHeap(this);
    }


    @Override
    public void add(Store a) {
        if (a == null)
            return;
        ensureCapacity(size + 1);
        heap[++size] = a.copyInstance();
        heapUp(size);
    }

    @Override
    public Store getHighestSalesStore() {
        if (isEmpty())
            return null;
        Store max = heap[1];
        swap(1, size);
        heap[size] = null;
        size--;
        heapDown(1);
        return max;
    }

    @Override
    public void clear() {
        for (int i = 1; i <= size; i++)
            heap[i] = null;
        size = 0;
    }
    @Override
    public int getSize() {
        return size;
    }
    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    private void ensureCapacity(int minCap) {
        if (minCap < heap.length)
            return;

        int newCap = heap.length;
        if (newCap == 0)
            newCap = 2;

        while (newCap <= minCap) {
            newCap *= 2;
        }

        Store[] newHeap = new Store[newCap];
        for (int i = 1; i <= size; i++) {
            newHeap[i] = heap[i];
        }
        heap = newHeap;

    }

    private int salesAt(int i) {
        return heap[i].getSales();
    }

    private void heapUp(int k) {
        while (k > 1) {
            int p = k / 2;
            if (salesAt(p) >= salesAt(k))
                break;
            swap(p, k);
            k = p;
        }
    }

    private void heapDown(int k) {
        while (2 * k <= size) {
            int j = 2 * k;
            if (j < size && salesAt(j) < salesAt(j + 1)) j++; // choose larger child
            if (salesAt(k) >= salesAt(j))
                break;
            swap(k, j);
            k = j;
        }
    }

    private void swap(int i, int j) {
        Store t = heap[i];
        heap[i] = heap[j];
        heap[j] = t;
    }

    public static void heapsort(Store[] pa) {
        PriorityQueueHeap pq = new PriorityQueueHeap();
        for (Store s : pa)
            pq.add(s);
        int i = 0;
        while (!pq.isEmpty()) {
            pa[i++] = pq.getHighestSalesStore();
        }
    }

    public static void main(String[] args) {
        String path = "src/stores.txt";

        Store[] stores = loadStores(path);

        heapsort(stores);

        System.out.println("Sorted");
        for (Store s : stores) {
            System.out.printf("%-25s sales=%d%n", s.getOwner(), s.getSales());
        }

        PriorityQueueHeap pq = new PriorityQueueHeap();
        for (Store s : stores)
            pq.add(s);
        PriorityQueueHeap pqCopyHeap = new PriorityQueueHeap(pq);
        PriorityQueueHeap pqCopyInst = pq.copyInstance();

        System.out.println();
        System.out.println("Is CopyHeap size = Original Heap size? " + (pqCopyHeap.getSize() == pq.getSize()));
        System.out.println("Is CopyInstance size = Original Heap size? " + (pqCopyInst.getSize() == pq.getSize()));

        Store a = pqCopyHeap.getHighestSalesStore();
        Store b = pqCopyInst.getHighestSalesStore();
        System.out.println("Removed from copyHeap: " + a);
        System.out.println("Removed from copyMeth: " + b);
        System.out.println("Original still size: " + pq.getSize());
    }


    private static Store[] loadStores(String path) {
        Store[] stores = new Store[1000];
        int i = 0;
        try (Scanner sc = new Scanner(new File(path))) {
            while (sc.hasNextLine() && i < 1000) {
                String owner = sc.nextLine().trim();
                String salesLine = sc.nextLine().trim();
                int sales = Integer.parseInt(salesLine);
                stores[i++] = new Store(owner, sales);
            }
        }
        catch (FileNotFoundException e) {
            System.err.println("File not found: " + path);
        } catch (Exception e) {
            System.err.println("Load error: " + e.getMessage());
        }

        Store[] result = new Store[i];
        for (int j = 0; j < i; j++) {
            result[j] = stores[j];
        }
        return result;
    }
}