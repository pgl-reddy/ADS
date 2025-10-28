import java.util.*;

public class MMHeap {
    List<Integer> heap = new ArrayList<>();

    void insert(int val) {
        heap.add(val);
        int i = heap.size() - 1;
        int p = (i - 1) / 2;
        if(isMinLevel(i)) {
            if(p >= 0 && heap.get(i) > heap.get(p)) {
                swap(i, p);
                bubbleUpMax(p);
            } else {
                bubbleUpMin(i);
            }
        } else {
            if(p >= 0 && heap.get(i) < heap.get(p)) {
                swap(i, p);
                bubbleUpMin(p);
            } else {
                bubbleUpMax(i);
            }
        }
    }

    int delMin() {
        if(heap.isEmpty()) return -1;
        int min = heap.get(0);
        int last = heap.remove(heap.size() - 1);
        if(!heap.isEmpty()) {
            heap.set(0, last);
            bubbleDownMin(0);
        }
        return min;
    }

    int delMax() {
        if(heap.isEmpty()) return -1;
        if(heap.size() == 1) return heap.remove(0);
        int maxi = 1;
        if(heap.size() > 2 && heap.get(2) > heap.get(1)) maxi = 2;
        int max = heap.get(maxi);
        int last = heap.remove(heap.size() - 1);
        if(maxi < heap.size()) {
            heap.set(maxi, last);
            bubbleDownMax(maxi);
        }
        return max;
    }

    boolean search(int val) {
        return heap.contains(val);
    }

    void bubbleUpMin(int i) {
        while(i > 2) {
            int gp = (i - 3) / 4;
            if(heap.get(i) < heap.get(gp)) {
                swap(i, gp);
                i = gp;
            } else break;
        }
    }

    void bubbleUpMax(int i) {
        while(i > 2) {
            int gp = (i - 3) / 4;
            if(heap.get(i) > heap.get(gp)) {
                swap(i, gp);
                i = gp;
            } else break;
        }
    }

    boolean isMinLevel(int i) {
        int level = (int)(Math.log(i+1) / Math.log(2));
        return level % 2 == 0;
    }

    void swap(int a, int b) {
        int temp = heap.get(a);
        heap.set(a, heap.get(b));
        heap.set(b, temp);
    }

    void bubbleDownMin(int i) {
        while (true) {
            int c = i;
            for(int child : C4GC(i)) {
                if(child < heap.size() && heap.get(child) < heap.get(c))
                    c = child;
            }
            if (c == i) break;
            swap(i, c);
            if(!isGC(i, c)) {
                int p = (c - 1) / 2;
                if(heap.get(c) > heap.get(p)) {
                    swap(c, p);
                }
            }
            i = c;
        }
    }

    void bubbleDownMax(int i) {
        while (true) {
            int c = i;
            for(int child : C4GC(i)) {
                if(child < heap.size() && heap.get(child) > heap.get(c))
                    c = child;
            }
            if(c == i) break;
            swap(i, c);
            if(!isGC(i, c)) {
                int p = (c - 1) / 2;
                if(heap.get(c) < heap.get(p)) {
                    swap(c, p);
                }
            }
            i = c;
        }
    }

    List<Integer> C4GC(int i) {
        List<Integer> list = new ArrayList<>();
        int[] t = { 2*i+1, 2*i+2 };
        for(int child : t) {
            if(child < heap.size()) {
                list.add(child);
                int L4C = 2*child + 1;
                int R4C = 2*child + 2;
                if(L4C < heap.size()) list.add(L4C);
                if(R4C < heap.size()) list.add(R4C);
            }
        }
        return list;
    }

    boolean isGC(int gp, int i) {
        int lc = 2*gp + 1;
        int rc = 2*gp + 2;
        return (i >= 2*lc+1 && i <= 2*rc+2);
    }

    void print() {
        System.out.println(heap);
    }

    public static void main(String[] args) {
        MMHeap heap = new MMHeap();
        Scanner sc = new Scanner(System.in);
        int choice, val;

        System.out.println("MinMax Operations:");
        System.out.println("1. Insert\n2. Delete Min\n3. Delete Max\n4. Search\n5. Display\n6. Exit");

        while(true) {
            System.out.print("Enter choice : ");
            choice = sc.nextInt();
            switch(choice) {
                case 1 -> {
                    System.out.print("Value : ");
                    val = sc.nextInt();
                    heap.insert(val);
                }
                case 2 -> {
                    val = heap.delMin();
                    System.out.println("Min : " + val);
                }
                case 3 -> {
                    val = heap.delMax();
                    System.out.println("Max : " + val);
                }
                case 4 -> {
                    System.out.print("Value to search : ");
                    System.out.println(heap.search(sc.nextInt()) ? "Found" : "Not Found");
                }
                case 5 -> heap.print();
                case 6 -> {
                    System.out.println("Exiting");
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid");
            }
        }
    }
}