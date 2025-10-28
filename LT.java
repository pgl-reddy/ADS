import java.util.Scanner;

class Node {
    int data;
    Node left;
    Node right;
    int npl;

    Node(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
        this.npl = 0;
    }
}
public class LT {
    Node root;
    Node merge(Node h1, Node h2) {
        if (h1 == null)
            return h2;
        if (h2 == null)
            return h1;
        if (h2.data < h1.data) {
            Node temp = h1;
            h1 = h2;
            h2 = temp;
        }
        h1.right = merge(h1.right, h2);
        if (getNPL(h1.left) < getNPL(h1.right)) {
            Node temp = h1.left;
            h1.left = h1.right;
            h1.right = temp;
        }
        // Update NPL
        h1.npl = getNPL(h1.right) + 1;
        return h1;
    }
    int getNPL(Node node) {
        return (node == null) ? -1 : node.npl;
    }
    // INSERTION
    void insert(int data) {
        Node newNode = new Node(data);
        root = merge(root, newNode);
    }
    // SEARCH
    boolean search(Node node, int key) {
        if (node == null)
            return false;
        if (node.data == key)
            return true;
        return search(node.left, key) || search(node.right, key);
    }
    boolean search(int key) {
        return search(root, key);
    }
    // DELETE
    void delete() {
        if (root == null)
            return;
        root = merge(root.left, root.right);
    }
    // DISPLAY
    void inorder(Node node) {
        if (node != null) {
            inorder(node.left);
            System.out.print(node.data + " ");
            inorder(node.right);
        }
    }
    void display() {
        inorder(root);
        System.out.println();
    }
    public static void main(String[] args) {
        LT tree = new LT();
        Scanner sc = new Scanner(System.in);
        int choice = 0;
        while (choice != 5) {
            System.out.println(
                    "Enter the operation you wanna do on the Tree:\n1. Insert\n2. Search\n3. Delete\n4. Display\n5. Exit");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter value to insert: ");
                    int insertVal = sc.nextInt();
                    tree.insert(insertVal);
                    break;

                case 2:
                    System.out.print("Enter value to search: ");
                    int searchVal = sc.nextInt();
                    boolean found = tree.search(searchVal);
                    System.out.println(found ? "Found" : "Not Found");
                    break;

                case 3:
                    tree.delete();
                    System.out.println("Deleted if existed.");
                    break;

                case 4:
                    System.out.println("BST (Inorder): ");
                    tree.display();
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }
        sc.close();

    }
}
