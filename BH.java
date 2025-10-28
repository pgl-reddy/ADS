class BinomialHeapNode {
    int key, degree;
    BinomialHeapNode parent, child, sibling;

    BinomialHeapNode(int key) {
        this.key = key;
    }
}

class BH {
    private BinomialHeapNode head;

    private BinomialHeapNode mergeTrees(BinomialHeapNode b1, BinomialHeapNode b2) {
        if (b1.key > b2.key) { BinomialHeapNode t = b1; b1 = b2; b2 = t; }
        b2.parent = b1;
        b2.sibling = b1.child;
        b1.child = b2;
        b1.degree++;
        return b1;
    }

    private BinomialHeapNode mergeHeaps(BinomialHeapNode h1, BinomialHeapNode h2) {
        if (h1 == null) return h2;
        if (h2 == null) return h1;

        BinomialHeapNode head, tail;
        if (h1.degree <= h2.degree) { head = h1; h1 = h1.sibling; }
        else { head = h2; h2 = h2.sibling; }
        tail = head;

        while (h1 != null && h2 != null) {
            if (h1.degree <= h2.degree) { tail.sibling = h1; h1 = h1.sibling; }
            else { tail.sibling = h2; h2 = h2.sibling; }
            tail = tail.sibling;
        }
        tail.sibling = (h1 != null) ? h1 : h2;
        return head;
    }

    private BinomialHeapNode unionHeaps(BinomialHeapNode h1, BinomialHeapNode h2) {
        BinomialHeapNode newHead = mergeHeaps(h1, h2);
        if (newHead == null) return null;

        BinomialHeapNode prev = null, curr = newHead, next = curr.sibling;
        while (next != null) {
            if (curr.degree != next.degree ||
                (next.sibling != null && next.sibling.degree == curr.degree)) {
                prev = curr; curr = next;
            } else {
                if (curr.key <= next.key) {
                    curr.sibling = next.sibling;
                    mergeTrees(curr, next);
                } else {
                    if (prev == null) newHead = next;
                    else prev.sibling = next;
                    mergeTrees(next, curr);
                    curr = next;
                }
            }
            next = curr.sibling;
        }
        return newHead;
    }

    public void insert(int key) {
        head = unionHeaps(head, new BinomialHeapNode(key));
    }

    public int extractMin() {
        if (head == null) return Integer.MIN_VALUE;
        BinomialHeapNode minNode = head, minNodePrev = null;
        BinomialHeapNode curr = head, prev = null;
        int min = curr.key;

        while (curr != null) {
            if (curr.key < min) { min = curr.key; minNode = curr; minNodePrev = prev; }
            prev = curr; curr = curr.sibling;
        }
        if (minNodePrev != null) minNodePrev.sibling = minNode.sibling;
        else head = minNode.sibling;

        BinomialHeapNode child = minNode.child, newHead = null;
        while (child != null) {
            BinomialHeapNode next = child.sibling;
            child.sibling = newHead;
            child.parent = null;
            newHead = child;
            child = next;
        }
        head = unionHeaps(head, newHead);
        return minNode.key;
    }

    private void decreaseKey(BinomialHeapNode node, int newKey) {
        if (newKey > node.key) return;
        node.key = newKey;
        while (node.parent != null && node.key < node.parent.key) {
            int t = node.key; node.key = node.parent.key; node.parent.key = t;
            node = node.parent;
        }
    }

    private BinomialHeapNode search(BinomialHeapNode node, int key) {
        if (node == null) return null;
        if (node.key == key) return node;
        BinomialHeapNode res = search(node.child, key);
        return (res != null) ? res : search(node.sibling, key);
    }

    public void delete(int key) {
        BinomialHeapNode node = search(head, key);
        if (node == null) return;
        decreaseKey(node, Integer.MIN_VALUE);
        extractMin();
    }

    public void print() {
        BinomialHeapNode curr = head;
        while (curr != null) {
            System.out.print("B" + curr.degree + ": ");
            printTree(curr, 0);
            curr = curr.sibling;
        }
    }

    private void printTree(BinomialHeapNode node, int indent) {
        for (int i = 0; i < indent; i++) System.out.print("  ");
        System.out.println(node.key);
        for (BinomialHeapNode c = node.child; c != null; c = c.sibling)
            printTree(c, indent + 1);
    }

    public static void main(String[] args) {
        BH heap = new BH();
        heap.insert(10); heap.insert(20); heap.insert(30);
        heap.insert(40); heap.insert(50);

        heap.print();
        System.out.println("Extracted min: " + heap.extractMin());
        heap.print();
        heap.delete(30);
        heap.print();
    }
}