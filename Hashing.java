import java.util.*;
class Hashing {
    private ArrayList<LinkedList<Integer>> table;
    private int size;
    public Hashing(int size) {
        this.size = size;
        table = new ArrayList<>(size);
        for (int i = 0; i < size; i++) table.add(new LinkedList<>());
    }
    private int hash(int key) {
        return key % size;
    }
    public void insert(int key) {
        int idx = hash(key);
        if (!table.get(idx).contains(key))
            table.get(idx).add(key);
    }
    public void delete(int key) {
        table.get(hash(key)).remove((Integer) key);
    }
    public boolean search(int key) {
        return table.get(hash(key)).contains(key);
    }
    public void display() {
        for (int i = 0; i < size; i++)
            System.out.println(i + " => " + table.get(i));
    }
    public static void main(String[] args) {
        Hashing dict = new Hashing(10);
        dict.insert(14);
        dict.insert(15);
        dict.insert(25);
        dict.insert(7);
        dict.insert(35);
        System.out.println("After insertion:");
        dict.display();
        System.out.println("Search 25: " + dict.search(25));
        dict.delete(25);
        System.out.println("After deletion of 25:");
        dict.display();
    }
}
