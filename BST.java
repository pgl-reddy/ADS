import java.util.Scanner;
class TreeNode {
    int key;
    TreeNode left, right;
    TreeNode(int item) {
        key = item;
        left = right = null;
    }
}
public class BST {
    TreeNode root;
    // INSERTION
    TreeNode insert(TreeNode root, int key) {
        if (root == null) return new TreeNode(key);
        if (key < root.key)
            root.left = insert(root.left, key);
        else if (key > root.key)
            root.right = insert(root.right, key);
        return root;
    }
    void insert(int key) {
        root = insert(root, key);
    }
    // SEARCH
    boolean search(TreeNode root, int key) {
        if (root == null) return false;
        if (key == root.key) return true;
        else if (key < root.key)
            return search(root.left, key);
        else
            return search(root.right, key);
    }
    boolean search(int key) {
        return search(root, key);
    }
    // DELETION
    TreeNode delete(TreeNode root, int key) {
        if (root == null) return null;
        if (key < root.key) {
            root.left = delete(root.left, key);
        } else if (key > root.key) {
            root.right = delete(root.right, key);
        } else {   // Key found
            // Node with right child only
            if (root.left == null) return root.right;
            //Node with left child only 
            else if (root.right == null) return root.left;
            // Node with two children: Get the inorder successor (smallest in the right subtree)
            root.key = minValue(root.right);
            root.right = delete(root.right, root.key);
        }
        return root;
    }
    void delete(int key) {
        root = delete(root, key);
    }
    int minValue(TreeNode node) {
        int min = node.key;
        while (node.left != null) {
            min = node.left.key;
            node = node.left;
        }
        return min;
    }
    void inorder(TreeNode root) {
        if (root != null) {
            inorder(root.left);//Left
            System.out.print(root.key + " ");//Node
            inorder(root.right);//Right
        }
    }
    void display() {
        inorder(root);
        System.out.println();
    }
    public static void main(String[] args) {
        BST bst = new BST();
        Scanner sc = new Scanner(System.in);
        int choice = 0;

        while (choice != 5) {
            System.out.println("Enter the operation you wanna do on the Tree:\n1. Insert\n2. Search\n3. Delete\n4. Display\n5. Exit");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter value to insert: ");
                    int insertVal = sc.nextInt();
                    bst.insert(insertVal);
                    break;

                case 2:
                    System.out.print("Enter value to search: ");
                    int searchVal = sc.nextInt();
                    boolean found = bst.search(searchVal);
                    System.out.println(found ? "Found" : "Not Found");
                    break;

                case 3:
                    System.out.print("Enter value to delete: ");
                    int deleteVal = sc.nextInt();
                    bst.delete(deleteVal);
                    System.out.println("Deleted if existed.");
                    break;

                case 4:
                    System.out.println("BST (Inorder): ");
                    bst.display();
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
